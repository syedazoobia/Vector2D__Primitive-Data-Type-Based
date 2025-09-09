public class Vector_2D {
    private float x;
    private float y;

    public Vector_2D(){
        this.x = 0;
        this.y = 0;
    }

    public Vector_2D(float x, float y){
        this.x = x;
        this.y = y;
    }

    public Vector_2D(Vector_2D other){
        this.x = other.x;
        this.y = other.y;
    }

    public void set(float x, float y){
        this.x= x;
        this.y = y;
    }

    public float getx(){
        return x;
    }

    public float gety(){
        return y;
    }

    public Vector_2D add(Vector_2D other){
        return new Vector_2D((this.x + other.x),(this.y + other.y));
    }

    public Vector_2D sub(Vector_2D other){
        return new Vector_2D(( this.x - other.x), (this.y - other.y));
    }

    public float dot_product(Vector_2D other){
        return ((this.x * other.x) + (this.y * other.y)); 
    }

    public float magnitude(){
        return (float) Math.sqrt((this.x * this.x + this.y * this.y));
    }

    public float cross_product(Vector_2D other){
        return ((this.x*other.y)-(this.y*other.x));
    }

    public Vector_2D normalize(){
        float mag = magnitude();
        if (mag == 0){
            return new Vector_2D(0,0);
        }
        return new Vector_2D(this.x / mag, this.y / mag);
    }

    @Override
    public String toString(){
        return "(" + x + "," + y +")";
    }


}
