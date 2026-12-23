package com.electrostock.controller;
import com.electrostock.model.*;import com.electrostock.repo.*;
import org.springframework.security.core.Authentication;import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;import java.time.*;import java.util.*;
@RestController @RequestMapping("/api/attendance")
public class AttendanceController{
 private final AttendanceRepository records;private final UserRepository users;
 public AttendanceController(AttendanceRepository r,UserRepository u){records=r;users=u;}
 @GetMapping("/me") public List<Attendance> mine(Authentication a){AppUser u=users.findByEmail(a.getName()).orElseThrow();return records.findByUserIdOrderByAttendanceDateDesc(u.getId());}
 @GetMapping @PreAuthorize("hasRole('OWNER')") public List<Attendance> all(){return records.findAllByOrderByAttendanceDateDesc();}
 @PostMapping("/check-in") public Attendance checkIn(Authentication a){
  AppUser u=users.findByEmail(a.getName()).orElseThrow();Attendance x=new Attendance();x.setUser(u);x.setAttendanceDate(LocalDate.now());x.setCheckIn(LocalTime.now());return records.save(x);
 }
}
