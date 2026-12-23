package com.example.converter;

import android.app.Dialog;
import android.content.Context;
import android.graphics.*;
import android.graphics.drawable.ColorDrawable;
import android.text.*;
import android.view.View;
import android.view.Window;
import android.view.animation.OvershootInterpolator;

public class Boom {

    public static void show(Context context, String message) {
        Dialog dialog = new Dialog(context);
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE);

        BoomView view = new BoomView(context, message);
        view.setOnClickListener(v -> dialog.dismiss()); // закрытие по нажатию
        dialog.setContentView(view);
        dialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialog.show();

        view.setScaleX(0f);
        view.setScaleY(0f);
        view.setRotation(-90f);
        view.animate().scaleX(1f).scaleY(1f).rotation(0f)
                .setDuration(600).setInterpolator(new OvershootInterpolator(2f));
    }

    private static class BoomView extends View {
        private final String message;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final TextPaint textPaint = new TextPaint(Paint.ANTI_ALIAS_FLAG);

        BoomView(Context context, String message) {
            super(context);
            this.message = message;
        }

        @Override
        protected void onMeasure(int w, int h) {
            int size = (int) (getResources().getDisplayMetrics().widthPixels * 0.9f);
            setMeasuredDimension(size, size);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            float c = getWidth() / 2f;
            drawStar(canvas, c, c, Color.RED);
            drawStar(canvas, c, c * 0.82f, Color.rgb(255, 140, 0));
            drawStar(canvas, c, c * 0.66f, Color.YELLOW);

            textPaint.setColor(Color.BLACK);
            textPaint.setTextSize(getWidth() / 22f);
            textPaint.setFakeBoldText(true);
            int textWidth = (int) (getWidth() * 0.48f);
            StaticLayout layout = StaticLayout.Builder
                    .obtain(message, 0, message.length(), textPaint, textWidth)
                    .setAlignment(Layout.Alignment.ALIGN_CENTER)
                    .build();
            canvas.translate(c - textWidth / 2f, c - layout.getHeight() / 2f);
            layout.draw(canvas);
        }

        private void drawStar(Canvas canvas, float center, float radius, int color) {
            Path path = new Path();
            int points = 32; // 16 лучей
            for (int i = 0; i < points; i++) {
                double angle = 2 * Math.PI * i / points;
                float r = (i % 2 == 0) ? radius : radius * 0.72f;
                float x = center + (float) (r * Math.cos(angle));
                float y = center + (float) (r * Math.sin(angle));
                if (i == 0) path.moveTo(x, y);
                else path.lineTo(x, y);
            }
            path.close();
            paint.setColor(color);
            canvas.drawPath(path, paint);
        }
    }
}