package com.amazingcode.in.tms.clubmanager.service.impl;

import com.amazingcode.in.tms.clubmanager.entity.BackOutMembers;
import com.amazingcode.in.tms.clubmanager.repository.BackOutMemberRepository;
import com.amazingcode.in.tms.clubmanager.service.BackOutMember;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BackOutMemberImpl implements BackOutMember {

    @Autowired
    private BackOutMemberRepository backOutMemberRepository;

    @Override
    public BackOutMembers createBackOutMember(BackOutMembers backOutMember) {
        return backOutMemberRepository.save(backOutMember);
    }

}
