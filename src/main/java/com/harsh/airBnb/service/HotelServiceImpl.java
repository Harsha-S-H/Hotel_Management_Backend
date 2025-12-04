package com.harsh.airBnb.service;

import com.harsh.airBnb.Repository.HotelRepository;
import com.harsh.airBnb.dto.HotelDetails;
import com.harsh.airBnb.dto.HotelDto;
import com.harsh.airBnb.dto.RoomDto;
import com.harsh.airBnb.entity.Hotels;
import com.harsh.airBnb.entity.Room;
import com.harsh.airBnb.entity.User;
import com.harsh.airBnb.exception.ResourceNotFoundException;
import com.harsh.airBnb.exception.UnAuthorisedException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

import static com.harsh.airBnb.util.AppUtils.getCurrentUser;

@Service
@RequiredArgsConstructor
@Slf4j
public class HotelServiceImpl implements HotelServiceInterface{

    private final HotelRepository hotelRepository;
    private final ModelMapper modelMapper;
    private final InventoryService inventoryService;
    private final RoomServiceInterface roomService;



    @Override
    public HotelDto createNewHotels(HotelDto hotelDto) {
        log.info("Creating a new hotel with name: {}",hotelDto.getName());

        log.info("Incoming HotelDto: {}", hotelDto);
        Hotels hotels = modelMapper.map(hotelDto, Hotels.class);
        hotels.setActive(false);

        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        hotels.setOwner(user);

        hotels=hotelRepository.save(hotels);
        return modelMapper.map(hotels,HotelDto.class);
    }

    @Override
    public HotelDto getHotelById(Long id) {
        log.info("Finding the hotel by id:"+id);
        Hotels hotels=hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id"+id));
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(!user.equals(hotels.getOwner())) {
            throw new UnAuthorisedException("This user does not own this hotel with id: "+id);
        }
        return modelMapper.map(hotels,HotelDto.class);
    }

    @Override
    public HotelDto  updateHotelById(Long id, HotelDto hoteldto){
        log.info("Finding the hotel by id:"+id);
        Hotels hotels=hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id"+id));
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(!user.equals(hotels.getOwner())) {
            throw new UnAuthorisedException("This user does not own this hotel with id: "+id);
        }
        modelMapper.map(hoteldto,hotels);
        hotels.setId(id);
        hotels=hotelRepository.save(hotels);

        return modelMapper.map(hotels,HotelDto.class);
    }

    @Override
    @Transactional
    public void deleteHotelById(Long id) {
        Hotels hotels=hotelRepository
                .findById(id)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id"+id));
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        if(!user.equals(hotels.getOwner())) {
            throw new UnAuthorisedException("This user does not own this hotel with id: "+id);
        }


        for(Room room: hotels.getRooms()){
        inventoryService.deleteInventoryByRoom(room);
        roomService.deleteRoomById(room.getId());
        }
        hotelRepository.deleteById(id);

    }

    @Override
    @Transactional
    public void activateHotel(Long hotelid) {
        log.info("Finding the hotel by id to activate:"+hotelid);
        Hotels hotels=hotelRepository
                .findById(hotelid)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id"+hotelid));
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();

        if(!user.equals(hotels.getOwner())) {
            throw new UnAuthorisedException("This user does not own this hotel with id: "+ hotelid);
        }
        hotels.setActive(true);

        for(Room room: hotels.getRooms()){
            inventoryService.addYearInventory(room);
        }
    }

    @Override
    public List<HotelDto> getAllHotels() {
        User user = getCurrentUser();
        log.info("Getting all hotels for the admin user with ID: {}", user.getId());
        List<Hotels> hotels = hotelRepository.findByOwner(user);

        return hotels
                .stream()
                .map((element) -> modelMapper.map(element, HotelDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public HotelDetails getHotelDetails(Long hotelid) {

        Hotels hotels=hotelRepository
                .findById(hotelid)
                .orElseThrow(()->new ResourceNotFoundException("Hotel not found with id"+hotelid));
        List<RoomDto> room = hotels.getRooms().stream()
                .map((element)->modelMapper.map(element, RoomDto.class)).toList();

        return new HotelDetails(modelMapper.map(hotels,HotelDto.class), room);


    }


}
