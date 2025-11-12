package springdi_xml_exam.bean;

public class Score {
	
	private int kor;
	private int eng;
	private int math;
	private int sum;
	private float avg;
	
	
	public Score() {
		// TODO Auto-generated constructor stub
	}


	public Score(int kor, int eng, int math, int sum, float avg) {
		super();
		this.kor = kor;
		this.eng = eng;
		this.math = math;
		this.sum = sum;
		this.avg = avg;
	}


	public int getKor() {
		return kor;
	}


	public void setKor(int kor) {
		this.kor = kor;
	}


	public int getEng() {
		return eng;
	}


	public void setEng(int eng) {
		this.eng = eng;
	}


	public int getMath() {
		return math;
	}


	public void setMath(int math) {
		this.math = math;
	}


	public int getSum() {
		return sum;
	}


	public void setSum(int sum) {
		this.sum = sum;
	}


	public float getAvg() {
		return avg;
	}


	public void setAvg(float avg) {
		this.avg = avg;
	}


	@Override
	public String toString() {
		return "Score [국어=" + kor + ", 영어=" + eng + ", 수학=" + math + ", sum=" + sum + ", avg=" + avg + "]";
	}
}

	