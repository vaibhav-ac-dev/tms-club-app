package com.amazingcode.in.tms.clubmanager.service;

import java.util.List;

import com.amazingcode.in.tms.clubmanager.entity.MemberShip;
import com.amazingcode.in.tms.clubmanager.response.MemberShipResponse;

public interface MemberShipService {

    MemberShip createMemberShip(MemberShip memberShip);

    MemberShip getMemberShip(String memberShipTitle);

    MemberShip updateMemberShip(String memberShipTitle, MemberShip memberShip);

    void deleteMemberShip(String memberShipTitle);

    List<MemberShipResponse> getAllMemberShip();

}
