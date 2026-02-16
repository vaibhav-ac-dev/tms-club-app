package com.amazingcode.in.tms.clubmanager.service;

import java.util.List;


import com.amazingcode.in.tms.clubmanager.entity.AllocateRole;
import com.amazingcode.in.tms.clubmanager.entity.Meeting;
import com.amazingcode.in.tms.clubmanager.request.AllocateRoleRequest;
import com.amazingcode.in.tms.clubmanager.response.WeekRoleResponse;

public interface AllocateRoleService {

    List<AllocateRole> getAllAllocateRoles();

    void deleteAllocateRole(Long allocationNumber);

    AllocateRole updateAllocateRole(Long allocationNumber, AllocateRole allocateRole);

    AllocateRole getAllocateRoleByNumber(Long allocationNumber);

    AllocateRole createAllocateRole(AllocateRole allocateRole);

    void createAllocateRoles(List<AllocateRoleRequest> allocateRoles);

    List<AllocateRole> getRoleMemberPairs(Long meetingNumber);

    List<Meeting> getAllMeetings(String memberNumber);

    List<AllocateRole> allocateRoles(Long meetingNumber , List<WeekRoleResponse> roles);

    List<AllocateRole> getAllMemberAllocation(String memberNumber);
}
