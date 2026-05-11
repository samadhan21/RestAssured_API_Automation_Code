 package pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductPOJOLombok {

	private int id;
	private String title;
	private float price;
	private String description;
	private String category;
	private String image;
	private Rating rating;

	@Data
	@NoArgsConstructor
	@AllArgsConstructor
	public static class Rating {
		private float rate;
		private int count;

	}

	
}
