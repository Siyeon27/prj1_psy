package admin.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.JOptionPane;

import admin.view.AdminMainDesign;
import admin.view.EmpMgmDesign;

/**
 * 관리자 메인 화면의 버튼 이벤트와 창 닫기 이벤트를 처리하는 클래스
 * 각 출력되는 문장에 맞게 클래스를 넣어주시면 됩니다
 */
public class AdminMainEvt extends WindowAdapter implements ActionListener {
	private AdminMainDesign amd;
	
	public AdminMainEvt(AdminMainDesign amd) {
		this.amd = amd;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if(e.getSource() == amd.getJbtnEmp()) {
			new EmpMgmDesign();
		} else if(e.getSource() == amd.getJbtnDept()) {
			System.out.println("부서관리 클래스를 넣어주세요!");
		} else if(e.getSource() == amd.getJbtnAttendance()) {
			System.out.println("근태관리 클래스를 넣어주세요!");
		} else if(e.getSource() == amd.getJbtnVacation()) {
			System.out.println("휴가관리 클래스를 넣어주세요!");
		} else if(e.getSource() == amd.getJbtnSal()) {
			System.out.println("급여관리 클래스를 넣어주세요!");
		} else {
			JOptionPane.showMessageDialog(amd, "등록된 버튼 외의 것을 선택하셨습니다.");
		}
	}
	
	@Override
	public void windowClosing(WindowEvent we) {
		amd.dispose();
	}
}
