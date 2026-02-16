package com.amazingcode.in.tms.clubmanager.service;

import java.util.List;

import com.amazingcode.in.tms.clubmanager.entity.Meeting;

public interface MeetingService {

    Meeting createMeeting(Meeting meeting);

    Meeting getMeetingByNumber(Long meetingNumber);

    Meeting updateMeeting(Meeting meeting);

    void deleteMeeting(Long meetingNumber);

    List<Meeting> getAllMeetings();

    Integer getMeetingCount();
}
