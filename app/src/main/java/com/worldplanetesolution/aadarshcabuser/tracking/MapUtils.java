package com.worldplanetesolution.aadarshcabuser.tracking;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;

import com.google.android.gms.maps.model.LatLng;
import com.worldplanetesolution.aadarshcabuser.R;

import java.util.ArrayList;


public class MapUtils {

    public static Bitmap getCarBitmap(Context context){
        Bitmap bitmapFactory = BitmapFactory.decodeResource(context.getResources(), R.drawable.ic_car);
        return Bitmap.createScaledBitmap(bitmapFactory,50,100,false);
    }

    public static Bitmap getOriginDestinationMarkerBitmap(){
        int height = 20;
        int width = 20;
        float width_f = 20;
        float height_f = 20;
        Bitmap bitmap = Bitmap.createBitmap(height,width,Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmap);
        Paint paint = new Paint();
//        paint.setColor(Color.parseColor(String.valueOf(R.color.black)));
        paint.setStyle(Paint.Style.FILL);
        paint.isAntiAlias();
        canvas.drawRect(0f,0f,width_f,height_f,paint);

        return bitmap;

    }

    public static float getRotation(LatLng startLat, LatLng endLat){
        double latDifference = Math.abs(startLat.latitude-endLat.latitude);
        double  lngDifference = Math.abs(startLat.longitude-endLat.longitude);
        float rotation = -1F;

        if(startLat.latitude < endLat.latitude && startLat.longitude < endLat.longitude){

            rotation = (float) Math.toDegrees(Math.atan(lngDifference/latDifference));

        } else if(startLat.latitude >= endLat.latitude && startLat.longitude < endLat.longitude){

            rotation = (float) (90 - Math.toDegrees(Math.atan(lngDifference / latDifference)) + 90);

        }else if(startLat.latitude >= endLat.latitude && startLat.longitude >= endLat.longitude){

            rotation = (float) (90 - Math.toDegrees(Math.atan(lngDifference / latDifference)) + 180);

        }else if(startLat.latitude < endLat.latitude && startLat.longitude >= endLat.longitude){

            rotation = (float) (90 - Math.toDegrees(Math.atan(lngDifference / latDifference)) + 270);

        }

        return rotation;

    }

    public static ArrayList<LatLng> getListOfLocations(){
        ArrayList<LatLng> locationList = new ArrayList<>();
        locationList.add(new LatLng(21.085077, 79.095606));
        locationList.add(new LatLng(21.086720, 79.095968));
        locationList.add(new LatLng(21.088914, 79.096487));
        locationList.add(new LatLng(21.090896, 79.097090));
        locationList.add(new LatLng(21.093003, 79.097978));
        locationList.add(new LatLng(21.095603, 79.098965));
        locationList.add(new LatLng(21.096907, 79.099582));
        locationList.add(new LatLng(21.098860, 79.100768));
        locationList.add(new LatLng(21.101293, 79.101742));
        locationList.add(new LatLng(21.105129, 79.102295));
        return locationList;
    }
}
