package com.hotelmanagementapp.rep;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotelmanagementapp.entity.IssueRecord;

public interface IssueRecordRep extends JpaRepository<IssueRecord, Long> {

}
