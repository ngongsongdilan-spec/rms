package com.rms.service;

import com.rms.dto.ReservationRequest;
import com.rms.dto.ReservationResponse;
import com.rms.exception.ResourceNotFoundException;
import com.rms.model.Customer;
import com.rms.model.OfflineReservation;
import com.rms.model.OnlineReservation;
import com.rms.model.Reservation;
import com.rms.repository.CustomerRepository;
import com.rms.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ReservationService {
    private final ReservationRepository reservationRepo;
    private final CustomerRepository customerRepo;

    public ReservationService(ReservationRepository reservationRepo, CustomerRepository customerRepo) {
        this.reservationRepo = reservationRepo;
        this.customerRepo = customerRepo;
    }

    public List<ReservationResponse> getAll() {
        return reservationRepo.findAll().stream().map(this::toResponse).collect(Collectors.toList());
    }

    public List<ReservationResponse> getByCustomerEmail(String email) {
        return reservationRepo.findAll().stream()
            .filter(r -> r.getCustomerEmail() != null && r.getCustomerEmail().equals(email))
            .map(this::toResponse)
            .collect(Collectors.toList());
    }

    public ReservationResponse getById(Long id) {
        Reservation r = reservationRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        return toResponse(r);
    }

    @Transactional
    public ReservationResponse create(ReservationRequest req, String customerEmail) {
        Customer customer = customerRepo.findByUsername(customerEmail).orElse(null);
        String name = customer != null ? customer.getName() : "Guest";

        OnlineReservation reservation = new OnlineReservation(req.getDate(), req.getTime(), req.getGuests(), customerEmail);
        reservation.setCustomerEmail(customerEmail);
        reservation.setCustomerName(name);
        reservation.confirmReservation();
        return toResponse(reservationRepo.save(reservation));
    }

    @Transactional
    public ReservationResponse update(Long id, ReservationRequest req) {
        Reservation r = reservationRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        r.setDate(req.getDate());
        r.setTime(req.getTime());
        r.setGuestCount(req.getGuests());
        return toResponse(reservationRepo.save(r));
    }

    @Transactional
    public void cancel(Long id) {
        Reservation r = reservationRepo.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Reservation", "id", id));
        r.cancelReservation();
        reservationRepo.save(r);
    }

    private ReservationResponse toResponse(Reservation r) {
        return new ReservationResponse(r.getId(), r.getDate(), r.getTime(),
            r.getGuestCount(), r.getStatus(), r.getCustomerEmail(), r.getCustomerName());
    }
}
