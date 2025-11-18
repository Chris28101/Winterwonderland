package com.example.winterwonderland;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.application.Application;
import javafx.scene.shape.Line;
public class WinterWonderland extends Application{
    @Override
    public void start(Stage stage) throws Exception{
        Group group = new Group();

        //add image
        Image backgroundImage = new Image("file:subaru.jfif");
        // display image
        ImageView bgImageView = new ImageView();
        bgImageView.setImage(backgroundImage);
        bgImageView.setPreserveRatio(true);
        bgImageView.setFitWidth(875);




        //add nodes
        group.getChildren().addAll(bgImageView);

        //call drawSnoflake
        drawSnowflake(100,100,30,group);
        randDrawSnowFlake(875,50,group, 50);


        //setup stage
        Scene scene = new Scene(group,875,480);

        stage.setScene(scene);
        stage.setTitle("Winter");
        stage.show();
    }

    /**
     * Draw snowflake with middle line at x,y. The size is 30px
     * @param x Start of middle line at the x plane
     * @param y Start of middle line on the y plane
     * @param size width of line
     * @param g group for snowflake
     */
    public void drawSnowflake(double x,double y,double size, Group g){
        //horizontal line
        Line horizontal = new Line(x,y, x+ size, y);
        horizontal.setStrokeWidth(3);
        horizontal.setStroke(Color.WHITE);
        //slanted line to the left
        Line slantLeft = new Line(x,y-size/2,x+size,y+size/2);
        slantLeft.setStrokeWidth(3);
        slantLeft.setStroke(Color.WHITE);

        //slanted line to the right
        Line slantRight = new Line(x,y+size/2,x+size,y-size/2);
        slantRight.setStrokeWidth(3);
        slantRight.setStroke(Color.WHITE);

        //random snowflakes





        //addline to group
        g.getChildren().addAll(horizontal, slantLeft, slantRight);
    }
    public void randDrawSnowFlake(double maxVal, double maxSize , Group g, double runTime) {

        //for loop

        for (double i = 0; i <= runTime; i++ ){

            //snowflakes
            double x =(int)(Math.random() * maxVal) + 1;
            double y =(int)(Math.random() * maxVal) + 1;

            double size = maxSize;
            Line horizontal = new Line(x,y, x+ size, y);
            horizontal.setStrokeWidth(3);
            horizontal.setStroke(Color.WHITE);
            //slanted line to the left
            Line slantLeft = new Line(x,y-size/2,x+size,y+size/2);
            slantLeft.setStrokeWidth(3);
            slantLeft.setStroke(Color.WHITE);


            //slanted line to the right
            Line slantRight = new Line(x,y+size/2,x+size,y-size/2);
            slantRight.setStrokeWidth(3);
            slantRight.setStroke(Color.WHITE);
            g.getChildren().addAll(horizontal, slantLeft, slantRight);
        }




    }
}
