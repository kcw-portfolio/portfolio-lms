package com.chonnam.clu.budget.repositories;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.chonnam.clu.budget.models.BudgetPlan;
import com.chonnam.clu.budget.repositories.custom.BudgetPlanRepositoryCustom;
import com.chonnam.clu.budget.repositories.custom.BudgetRepositoryCustom;
import com.chonnam.clu.program.repositories.CustomRepository;

public interface BudgetRepository extends JpaRepository<BudgetPlan, Long>, BudgetRepositoryCustom, CustomRepository<BudgetPlan, Long> {

}
