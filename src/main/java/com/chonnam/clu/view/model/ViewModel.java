package com.chonnam.clu.view.model;

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ViewModel implements Serializable {
	
    /**
	 * 
	 */
	private boolean searchable = false;
	private boolean orderable = false;
	private static final long serialVersionUID = 1L;
	public interface DefaultView {}
    public interface MembersView extends DefaultView {}
    public interface FacilitiesView extends DefaultView {}
    public interface SensorsView extends DefaultView {}    
    public interface WorksView extends DefaultView {}
    public interface MemberDeleteErrorHandleView extends DefaultView {}
    public interface FacilityDeleteErrorHandleView extends DefaultView {}
    //public interface DataTablesOutputView extends DefaultView, DataTablesOutput.View, FacilitiesView, MembersView, SensorsView, WorksView, MemberDeleteErrorHandleView, FacilityDeleteErrorHandleView {}

}
