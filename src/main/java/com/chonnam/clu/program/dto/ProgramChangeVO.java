package com.chonnam.clu.program.dto;

import com.chonnam.clu.program.models.*;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@NoArgsConstructor
@Setter
public class ProgramChangeVO {

	private Long seq;
	private History history;
	private String reason;
	private Program program;
	private Integer degree;
	
	@Getter
	@NoArgsConstructor
	@Setter
	public static class History {
		
		private Program program;
		private List<Budget> budgets;
		private List<StudentVO> students;
		private List<Period> periods;
		private List<Schedule> schedules;
		
		
		@Builder
		public History(Program program,List<Budget> budgets,List<StudentVO> students,List<Period> periods,List<Schedule> schedules) {
			
			this.program = program;
			this.students = students;
			this.periods = periods;
			this.schedules = schedules;
			this.budgets = budgets;
		}

		public List<ProgramApply> studentToProgramApplies(Program program){
			return this.students.stream().
					map(student->
							ProgramApply.builder().
									program(program).
									student(student.toEntity()).
									applykind(2).
									applyStatus(1).
									build()).collect(Collectors.toList());
		}


		public List<ProgramPlanBudget> budgetsToProgramPlanBudgets(Program program){

			return this.budgets.stream().map(budget->
					ProgramPlanBudget.builder().
							programPlanBudget(new CommonCode(budget.getProgramPlanBudget().getSeq()))
							.program(program)
							.unitPrice(Double.parseDouble(budget.getUnitPrice()))
							.quantity(Double.parseDouble(budget.getQuantity()))
							.build()).
					collect(Collectors.toList());

		}

		public List<ProgramPlanSchedule> scheduleToProgramPlanSchedules(){

			return this.schedules.stream().map(schedule->ProgramPlanSchedule.builder()
					.description(schedule.getDescription()).note(schedule.getNote()).startDate(schedule.getStartDate())
					.startTime(schedule.getStartTime())
					.programPlanDetail(new ProgramPlanDetail(schedule.getProgramPlanDetail().getSeq()))
					.build()).collect(Collectors.toList());
		}

	};
	
	@Getter
	@NoArgsConstructor
	@ToString
	public static class StudentVO{
		
		private Long seq;
		private String id;
		private String registrationNo;
		private String name;
		private String studentNo;	
		private String phone;
		private String email;
		private String grade;
		private String genderName;
		private String universityName;
		private Department department;
		private String departmentName;
		private String nameEn;
		
		
		@Builder
		public StudentVO(Long seq,String id,String registrationNo,String name,String studnetNo,String phone,String email,String grade,String genderName,String universityName,Department department,String nameEn,String departmentName) {
			
			this.seq = seq;
			this.id = id;
			this.registrationNo = registrationNo;
			this.name = name;
			this.studentNo = studnetNo;
			this.phone = phone;
			this.email = email;
			this.grade = grade;
			this.genderName = genderName;
			this.universityName = universityName;
			this.department = department;
			this.nameEn = nameEn;
			this.departmentName = departmentName;
		}
		
		public Student toEntity() {
			return new Student(this.getSeq());
		}
		
		
	}
	
	
	@Getter
	@NoArgsConstructor
	public static class Schedule {
		
		private String startTime;
		private String startDate;
		private ProgramPlanDetail programPlanDetail;
		private String note;
		private String description;
		
		@Builder
		public Schedule(ProgramPlanSchedule programPlanSchedule) {
			
			this.startTime = programPlanSchedule.getStartTime();
			this.startDate = programPlanSchedule.getStartDate().toString();
			this.programPlanDetail = programPlanSchedule.getProgramPlanDetail();
			this.note = programPlanSchedule.getNote();
			this.description = programPlanSchedule.getDescription();
			
		}
		
		public void applyProgramPlanDetailContent(List<Period> periods) {
				
//				Period period = periods.get(0);
//				ProgramPlanDetail planDetail = this.getProgramPlanDetail();
//				planDetail.setAgenda(period.getAgenda());
//				planDetail.setParticipatiants(period.getParticipatiants());
//				planDetail.setFuturePlan(period.getFuturePlan());
//				planDetail.
//				
//				
				
		}
		
	}

	@Getter
	@NoArgsConstructor
	public static class Programplandetail {
		
//		private String period;
//		private String participatiants;
//		private String futurePlan;
//		private String detailPlace;
//		private String agenda;
		private Long seq;
		
		
	}

	@Getter
	@NoArgsConstructor
	public static class Budget {
		
		private Long seq;
		private String unitPrice;
		private String quantity;
		private CommonCode programPlanBudget;
		private Program program;
		private String note;
		private String amount;
		private String output;
		
		@Builder
		public Budget(Long seq,String unitPrice,String quantity,CommonCode programPlanBudget,Program program,String note,String amount,String output) {
			this.seq = seq;
			this.unitPrice = unitPrice;
			this.quantity = quantity;
			this.programPlanBudget = programPlanBudget;
			this.program = program;
			this.note = note;
			this.amount = amount;
			this.output = output;
		}
		
		public void calculateSum() {
			this.amount = String.valueOf(Integer.parseInt(this.unitPrice) * Integer.parseInt(this.quantity));
			this.output = String.valueOf(Integer.parseInt(this.unitPrice))+" x "+ String.valueOf(Integer.parseInt(this.quantity)+" = "+this.amount);
		}
		
		
		public void appendProgramPlanBudgetCode(CommonCode code) {
			this.programPlanBudget = code;
		}

	}

	@Getter
	@NoArgsConstructor
	public static class Programplanbudget {
		
		private Long seq;
	}

	@Getter
	@NoArgsConstructor
	public static class Period {
		
		private String period;
		private String participatiants;
		private String futurePlan;
		private String detailPlace;
		private String agenda;
				
		@Builder
		public Period(String period,String participatiants,String futurePlan,String detailPlace,String agenda) {
			
			this.period = period;
			this.participatiants = participatiants;
			this.futurePlan = futurePlan;
			this.detailPlace = detailPlace;
			this.agenda = agenda;
		}
		
			
	}

	@Builder
	public ProgramChangeVO(History history, String reason, Long seq,Program program,Integer degree) {
		
		this.history = history;
		this.reason = reason;
		this.seq = seq;
		this.program = program;
		this.degree = degree;
	}

	
	/*
	 *  history - > DB 저장을 위한 json 문자열로 변환 
	 */
	public ProgramChange toEntity() throws JsonProcessingException {

		ObjectMapper mapper = new ObjectMapper();
		String historyStr = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(getHistory());
		
		List<String> itemSeqList = this.getHistory().getBudgets().stream().filter(x->x!=null && x.getProgramPlanBudget()!=null).map(x->x.getProgramPlanBudget().getSeq().toString()).collect(Collectors.toList());
		String itemSeqStr = String.join(",",itemSeqList);
		
		
		
		return ProgramChange.builder().reason(this.reason.toString()).
									  history(historyStr).
									  memberCount(getHistory().getProgram().getMemberCount()).
									  applyCount(getHistory().getStudents().size()).
									  itemCode(itemSeqStr.toString()).
									  program(program).
									  build();
	}
	
	
	public Long universitySeq() {
		return this.getHistory().getProgram().getUniversity().getSeq();
	}
	
	public Long courseSeq() {
		return this.getHistory().getProgram().getCourse().getSeq();
	}

	public Long classificationSeq() {
		return this.getHistory().getProgram().getProgramClassification().getSeq();
	}
	
	public Long programParentSeq() {
		return this.getHistory().getProgram().getProgramParent().getSeq();
	}
	public Long cooperationSeq() {
		return this.getHistory().getProgram().getCooperation().getSeq();
	}
	
	
	

}
