package com.amazingcode.in.tms.clubmanager.service;

import java.util.List;

import com.amazingcode.in.tms.clubmanager.entity.Member;
import com.amazingcode.in.tms.clubmanager.request.SearchCriteria;
import com.amazingcode.in.tms.clubmanager.response.MemberResponse;

public interface MemberService {
    Member createMember(Member member);

    Member getMember(String memberNumber);

    void updateMember(String memberNumber, Member member);

    void deleteMember(String memberNumber);

    List<MemberResponse> getAllMembers();

    List<Member> getAllMembersList();

    boolean validateMember(String memberNumber);

    Member getMemberbySearchCriteria(SearchCriteria serachCriteria);

    List<Member> getDeletedMembers();

    Integer getCountOfMembers();
}
