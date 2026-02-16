package com.amazingcode.in.tms.clubmanager.response;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class AllocateRoleResponse {

    private String memberName;

    private String roleName;

    private Long meetingNumber;

}
