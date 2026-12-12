package com.motionx.studio;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

public class EditorView extends View {
    private static class SceneObject {
        String name; boolean text; float x, y; int color;
        SceneObject(String n, boolean isText, int c) {
            name=n; text=isText; color=c; x=0.5f; y=0.5f;
        }
    }
    private final ArrayList<SceneObject> objects = new ArrayList<>();
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private int selected = -1;
    private float playhead = 0f;
    private float downX, downY;
    private boolean dragging = false;

    public EditorView(Context c, AttributeSet a) { super(c, a); setLayerType(View.LAYER_TYPE_SOFTWARE, null); }
    public void addObject(String name, boolean text) {
        objects.add(new SceneObject(name, text, text ? 0xFFF2E9FF : 0xFF986BEE));
        selected = objects.size()-1; invalidate();
    }
    public void selectObject(int index) { selected=index; invalidate(); }
    public void setPlayhead(float value) { playhead=value; invalidate(); }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float w=getWidth(), h=getHeight();
        canvas.drawColor(0xFF171421);
        paint.setColor(0xFF242033); paint.setStyle(Paint.Style.STROKE); paint.setStrokeWidth(1);
        for(int i=1;i<8;i++) canvas.drawLine(w*i/8f,0,w*i/8f,h,paint);
        for(int i=1;i<5;i++) canvas.drawLine(0,h*i/5f,w,h*i/5f,paint);
        paint.setStyle(Paint.Style.FILL);
        for(int i=0;i<objects.size();i++) {
            SceneObject o=objects.get(i);
            float cx=o.x*w, cy=o.y*h;
            if(o.text) {
                paint.setColor(o.color); paint.setTextAlign(Paint.Align.CENTER); paint.setTextSize(Math.max(22, Math.min(42,w/12f)));
                canvas.drawText("Your text",cx,cy,paint);
            } else {
                paint.setColor(o.color);
                canvas.drawRoundRect(new RectF(cx-75,cy-38,cx+75,cy+38),12,12,paint);
            }
            if(i==selected) {
                paint.setColor(0xFFB99AFF); paint.setStyle(Paint.Style.STROKE); paint.setStrokeWidth(2);
                canvas.drawRect(cx-95,cy-48,cx+95,cy+48,paint); paint.setStyle(Paint.Style.FILL);
            }
        }
        paint.setColor(0xFFFF75C8); paint.setStrokeWidth(2);
        float px=w*(playhead/10f);
        canvas.drawLine(px,0,px,h,paint);
    }

    @Override public boolean onTouchEvent(MotionEvent e) {
        float x=e.getX(), y=e.getY();
        if(e.getAction()==MotionEvent.ACTION_DOWN) {
            downX=x; downY=y; dragging=selected>=0; return true;
        }
        if(e.getAction()==MotionEvent.ACTION_MOVE && dragging && selected>=0) {
            SceneObject o=objects.get(selected);
            o.x=Math.max(0.08f,Math.min(0.92f,x/getWidth()));
            o.y=Math.max(0.12f,Math.min(0.88f,y/getHeight()));
            invalidate(); return true;
        }
        if(e.getAction()==MotionEvent.ACTION_UP) { dragging=false; performClick(); return true; }
        return true;
    }
    @Override public boolean performClick() { super.performClick(); return true; }
}
