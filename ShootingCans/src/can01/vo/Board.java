package can01.vo;

import java.util.Date;

public class Board {
private int boardNo;
private String boardTitle;
private String boardContent;
private String boardWriter;
private String password;
public Board(int boardNo, String boardTitle, String boardContent, String boardWriter, String password,
		String createDate) {
	super();
	this.boardNo = boardNo;
	this.boardTitle = boardTitle;
	this.boardContent = boardContent;
	this.boardWriter = boardWriter;
	this.password = password;
	this.createDate = createDate;
}
private String createDate;
@Override
public String toString() {
	return "Board [boardNo=" + boardNo + ", boardTitle=" + boardTitle + ", boardContent=" + boardContent
			+ ", boardWriter=" + boardWriter + ", password=" + password + ", createDate=" + createDate + "]";
}
public int getBoardNo() {
	return boardNo;
}
public void setBoardNo(int boardNo) {
	this.boardNo = boardNo;
}
public String getBoardTitle() {
	return boardTitle;
}
public void setBoardTitle(String boardTitle) {
	this.boardTitle = boardTitle;
}
public String getBoardContent() {
	return boardContent;
}
public void setBoardContent(String boardContent) {
	this.boardContent = boardContent;
}
public String getBoardWriter() {
	return boardWriter;
}
public void setBoardWriter(String boardWriter) {
	this.boardWriter = boardWriter;
}
public String getPassword() {
	return password;
}
public void setPassword(String password) {
	this.password = password;
}
public String getCreateDate() {
	return createDate;
}
public void setCreateDate(String createDate) {
	this.createDate = createDate;
}





	
	
	
	
	
}
