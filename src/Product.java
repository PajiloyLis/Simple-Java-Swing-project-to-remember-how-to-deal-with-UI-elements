
import java.util.List;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ivan
 */
public class Product {
    private int id;
    private String imagePath, name;
    private double price;
    private boolean hasAdditionalIngridients;
    private String[] additionalIngridients;
    private Boolean[] additionalIngridientsChecked;
    
    public Product(int id, String imagePath, String name, double price, boolean hasAdditionalIngridients, String[] additionalIngridients)
    {
        this.id = id;
        this.imagePath = imagePath;
        this.name = name;
        this.price = price;
        this.hasAdditionalIngridients = hasAdditionalIngridients;
        this.additionalIngridients = additionalIngridients;
        this.additionalIngridientsChecked = (additionalIngridients == null ? null : new Boolean[additionalIngridients.length]);
        if(hasAdditionalIngridients)
            for(int i = 0; i < additionalIngridientsChecked.length; ++i)
                additionalIngridientsChecked[i] = true;
    }
    
    public int Id()
    {
        return id;
    }
    
    public String imagePath()
    {
        return imagePath;
    }
    
    public String name()
    {
        return name;
    }
    
    public double price()
    {
        return price;
    }
    
    public boolean HasAdditionalIngridients()
    {
        return hasAdditionalIngridients;
    }
    
    public String[] AdditionalIngridients()
    {
        return additionalIngridients;
    }
    
    public Boolean[] AdditionalIngridientsChecked()
    {
        return additionalIngridientsChecked;
    }
    
    public void SetAdditionalIngridientsChecked(Boolean[] additionalIngridientsChecked)
    {
        if(this.additionalIngridientsChecked != null && additionalIngridientsChecked != null)
            this.additionalIngridientsChecked = additionalIngridientsChecked;
    }
}
