package com.electrostock.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
@Entity
public class Attendance {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(optional=false) private AppUser user;
 @Column(nullable=false) private LocalDate attendanceDate;
 private LocalTime checkIn;
 private LocalTime checkOut;
 public Long getId(){return id;} public AppUser getUser(){return user;} public void setUser(AppUser v){user=v;}
 public LocalDate getAttendanceDate(){return attendanceDate;} public void setAttendanceDate(LocalDate v){attendanceDate=v;}
 public LocalTime getCheckIn(){return checkIn;} public void setCheckIn(LocalTime v){checkIn=v;}
 public LocalTime getCheckOut(){return checkOut;} public void setCheckOut(LocalTime v){checkOut=v;}
}
