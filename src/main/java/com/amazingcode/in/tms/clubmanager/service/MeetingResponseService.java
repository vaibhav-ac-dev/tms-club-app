package com.amazingcode.in.tms.clubmanager.service;

import java.util.List;

import com.amazingcode.in.tms.clubmanager.entity.MeetingResponse;
import com.amazingcode.in.tms.clubmanager.response.MeetingResponseDTO;
import com.amazingcode.in.tms.clubmanager.response.MemberResponse;

public interface MeetingResponseService {

    MeetingResponse createMeetingResponse(MeetingResponse request);

    MeetingResponse getMeetingResponse(String memberNumber, Long meetingNumber);

    MeetingResponse updateMeetingResponse(String memberNumber, Long meetingNumber, MeetingResponse request);

    void deleteMeetingResponse(String memberNumber, Long meetingNumber);

    List<MeetingResponse> getAllMeetingResponses();

    List<MemberResponse> getAllMembers(Long meetingNumber);

    List<MeetingResponse> getAllMemberResponse(String memberNumber);

    List<MeetingResponseDTO> getUpcomingMeetingsWithResponses();
}
