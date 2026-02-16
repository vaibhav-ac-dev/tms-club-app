package com.amazingcode.in.tms.clubmanager.mapper;

import java.util.ArrayList;
import java.util.List;

import com.amazingcode.in.tms.clubmanager.entity.MemberShip;
import com.amazingcode.in.tms.clubmanager.response.MemberShipResponse;

public class MemberShipMapper {

    private MemberShipMapper(){}

    public static List<MemberShipResponse> memberShipToMemberShipResponse(List<MemberShip> memberShips)
    {
        List<MemberShipResponse> memberShipResponse = new ArrayList<>();
        for(int i=0;i<memberShips.size();i++)
        {
            MemberShipResponse response = new MemberShipResponse();
            response.setMemberShipTitle(memberShips.get(i).getMemberShipTitle());
            memberShipResponse.add(response);
        }
        return memberShipResponse;
    }
}
