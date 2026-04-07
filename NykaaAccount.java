class NykaaAccount {
    private int id; private String name; private String email;
    private int orders; private int wishlist;

    public void setId(int id){
		this.id=id;
		}
    public void setName(String name){
		this.name=name;
		}
    public void setEmail(String email){
		this.email=email;
		}
    public void setOrders(int orders){
		this.orders=orders;
		}
    public void setWishlist(int wishlist){
		this.wishlist=wishlist;
		}

    public int getId(){
		return id;
		}
    public String getName(){
		return name;
		}
    public String getEmail(){
		return email;
		}
    public int getOrders(){
		return orders;
		}
    public int getWishlist(){
		return wishlist;}
}