package model;

import java.util.List;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.ToString;

@Data
@EqualsAndHashCode
@ToString
@Getter
public class Pix {
	List<String> key;

	public void myPix() {
		for (Object run : key) {
			System.out.println(run);
		}
	}
}
