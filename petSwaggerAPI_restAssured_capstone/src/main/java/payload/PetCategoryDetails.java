package payload;

public class PetCategoryDetails {	
	
	    private String id;
	    private String name;
	    private String status;
	    private Category category;
	    // Getters and setters
	    public String getId() {
	        return id;
	    }
	    public void setId(String id) {
	        this.id = id;
	    }
	    public String getName() {
	        return name;
	    }
	    public void setName(String name) {
	        this.name = name;
	    }
	    public String getStatus() {
	        return status;
	    }
	    public void setStatus(String status) {
	        this.status = status;
	    }
	    public Category getCategory() {
	        return category;
	    }
	    public void setCategory(Category category) {
	        this.category = category;
	    }
	    
	    // Nested class for Category
	    public static class Category {
	        private String id;
	        private String name;
	        public Category(String id, String name) {
	            this.id = id;
	            this.name = name;
	        }
	        // Getters and setters
	        public String getId() {
	            return id;
	        }
	        public void setId(String id) {
	            this.id = id;
	        }
	        public String getName() {
	            return name;
	        }
	        public void setName(String name) {
	            this.name = name;
	        }
	    }
	}


