package com.amazingcode.in.tms.clubmanager.response;

import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class MeetingInformationDto {

    private Long meetingNumber;

    private String meetingTheme;

    private LocalDate meetingDate;

    private LocalDateTime meetingTime;

    private String memberNumber;

    private String firstName;

    private String lastName;

    private String response;

    private String reason;
}
