package com.amazingcode.in.tms.clubmanager.request;


import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AllocateRoleRequest {

    private Long allocationNumber;

    private String memberName;

    private String roleName;

    private Long meetingNumber;

}
