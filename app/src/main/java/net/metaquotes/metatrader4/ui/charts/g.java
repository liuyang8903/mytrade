package net.metaquotes.metatrader4.ui.charts;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.PopupWindow;
import defpackage.of1;
import defpackage.ro0;
import defpackage.u10;
import defpackage.y10;
import defpackage.yn2;
import java.util.ArrayList;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.common.MetaTraderBaseActivity;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class g extends PopupWindow implements PopupWindow.OnDismissListener {
    private static boolean o = false;
    private Activity m;
    b n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a {
        final String a;
        final Drawable b;
        final int c;

        public a(String str, Drawable drawable, int i) {
            this.a = str;
            this.b = drawable;
            this.c = i;
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    interface b {
        void a(int i);
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private class c extends View {
        private final ArrayList m;
        private final Paint n;
        private final Paint o;
        private final RectF p;
        private final Rect q;
        private boolean r;
        private final Handler s;
        private final Runnable t;
        private int u;
        private int v;
        private int w;
        private int x;

        /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
        class a implements Runnable {
            final /* synthetic */ g m;

            a(g gVar) {
                this.m = gVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.invalidate();
                c cVar = c.this;
                cVar.u -= 8;
                c cVar2 = c.this;
                cVar2.v--;
                if (c.this.v > 0) {
                    c.this.s.postDelayed(this, 16L);
                }
            }
        }

        public c(Context context) {
            super(context);
            this.r = false;
            this.v = 11;
            this.w = -1;
            this.x = -1;
            this.u = 180 - (11 * (-8));
            Paint paint = new Paint();
            this.n = paint;
            this.p = new RectF();
            Paint paint2 = new Paint();
            this.o = paint2;
            paint2.setTypeface(ro0.a(1, context));
            this.q = new Rect();
            paint.setAntiAlias(true);
            this.r = y10.a(context);
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            ArrayList arrayList = new ArrayList();
            this.m = arrayList;
            Resources resources = getResources();
            if (resources != null) {
                u10 u10Var = new u10(context);
                if (this.r) {
                    arrayList.add(new a(null, resources.getDrawable(R.drawable.ic_indicator_white), R.id.menu_indicators));
                    arrayList.add(new a(null, resources.getDrawable(R.drawable.ic_cross_white), R.id.menu_cross));
                    arrayList.add(new a(null, resources.getDrawable(R.drawable.ic_objects_white), R.id.menu_objects));
                } else {
                    arrayList.add(new a(null, u10Var.c(R.drawable.ic_chart_indicator, R.color.white), R.id.menu_indicators));
                    arrayList.add(new a(null, u10Var.c(R.drawable.ic_chart_cross, R.color.white), R.id.menu_cross));
                    arrayList.add(new a(null, u10Var.c(R.drawable.ic_objects, R.color.white), R.id.menu_objects));
                }
            }
            arrayList.add(new a(yn2.l(1), null, R.id.submenu_period_m1));
            arrayList.add(new a(yn2.l(5), null, R.id.submenu_period_m5));
            arrayList.add(new a(yn2.l(15), null, R.id.submenu_period_m15));
            arrayList.add(new a(yn2.l(30), null, R.id.submenu_period_m30));
            arrayList.add(new a(yn2.l(60), null, R.id.submenu_period_h1));
            arrayList.add(new a(yn2.l(240), null, R.id.submenu_period_h4));
            arrayList.add(new a(yn2.l(1440), null, R.id.submenu_period_d1));
            arrayList.add(new a(yn2.l(10080), null, R.id.submenu_period_w1));
            arrayList.add(new a(yn2.l(43200), null, R.id.submenu_period_mn));
            if (r0 != null) {
                int W = r0.W();
                if (W == 1) {
                    this.x = R.id.submenu_period_m1;
                } else if (W == 5) {
                    this.x = R.id.submenu_period_m5;
                } else if (W == 15) {
                    this.x = R.id.submenu_period_m15;
                } else if (W == 30) {
                    this.x = R.id.submenu_period_m30;
                } else if (W == 60) {
                    this.x = R.id.submenu_period_h1;
                } else if (W == 240) {
                    this.x = R.id.submenu_period_h4;
                } else if (W == 1440) {
                    this.x = R.id.submenu_period_d1;
                } else if (W == 10080) {
                    this.x = R.id.submenu_period_w1;
                } else if (W == 43200) {
                    this.x = R.id.submenu_period_mn;
                }
            }
            Handler handler = new Handler();
            this.s = handler;
            a aVar = new a(g.this);
            this.t = aVar;
            handler.postDelayed(aVar, 16L);
        }

        private int f(double d, double d2) {
            double width = d - (getWidth() / 2);
            double height = d2 - (getHeight() / 2);
            double sqrt = Math.sqrt((width * width) + (height * height));
            if (getResources() == null || sqrt < of1.c(70.0f, r2) || sqrt > of1.c(120.0f, r2) || this.m.size() == 0) {
                return -1;
            }
            int size = 360 / this.m.size();
            int atan2 = ((((int) (((Math.atan2(height, width) * 180.0d) / 3.141592653589793d) + 90.0d)) + (this.u + size)) / size) % this.m.size();
            return atan2 < 0 ? atan2 + this.m.size() : atan2;
        }

        @Override // android.view.View
        protected void onDraw(Canvas canvas) {
            int i;
            int i2;
            net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
            Resources resources = getResources();
            if (resources == null || r0 == null) {
                return;
            }
            int color = resources.getColor(this.r ? R.color.ring_menu_background_dark : R.color.ring_menu_background);
            int color2 = resources.getColor(this.r ? R.color.ring_menu_background_pressed_dark : R.color.ring_menu_background_pressed);
            int color3 = resources.getColor(this.r ? R.color.ring_menu_item_default_dark : R.color.ring_menu_item_default);
            int color4 = resources.getColor(this.r ? R.color.ring_menu_item_selected_dark : R.color.ring_menu_item_selected);
            float f = 50.0f;
            int c = (int) of1.c(50.0f, resources);
            int size = (180 / this.m.size()) + this.u;
            float f2 = c / 2;
            this.p.set(f2, f2, getWidth() - r6, getHeight() - r6);
            this.n.setStyle(Paint.Style.STROKE);
            this.n.setColor(color);
            this.n.setStrokeWidth(c);
            if (this.w >= 0) {
                float size2 = 360.0f / this.m.size();
                canvas.drawOval(this.p, this.n);
                this.n.setColor(color2);
                canvas.drawArc(this.p, (((this.w * size2) - this.u) - 90.0f) - (360 / this.m.size()), size2, false, this.n);
            } else {
                canvas.drawOval(this.p, this.n);
            }
            this.o.setTextSize(of1.c(16.0f, resources));
            int i3 = 0;
            int i4 = 0;
            while (i4 < this.m.size()) {
                float size3 = ((i4 * 360.0f) / this.m.size()) - size;
                a aVar = (a) this.m.get(i4);
                if (aVar != null) {
                    String str = aVar.a;
                    if (str != null) {
                        if (this.x == aVar.c) {
                            this.o.setColor(color4);
                        } else {
                            this.o.setColor(color3);
                        }
                        canvas.save();
                        canvas.rotate(size3, getWidth() / 2, getHeight() / 2);
                        this.o.getTextBounds(str, i3, str.length(), this.q);
                        float c2 = of1.c(f, resources);
                        Rect rect = this.q;
                        int i5 = ((int) ((c2 + rect.bottom) - rect.top)) / 2;
                        int width = getWidth();
                        Rect rect2 = this.q;
                        canvas.drawText(str, (width - (rect2.right - rect2.left)) / 2, i5, this.o);
                        canvas.restore();
                    } else if (aVar.b != null) {
                        double d = ((size3 - 90.0f) * 3.141592653589793d) / 180.0d;
                        i = i4;
                        double c3 = of1.c(95.0f, resources);
                        i2 = size;
                        int cos = ((int) (c3 * Math.cos(d))) + (getWidth() / 2);
                        int sin = ((int) (c3 * Math.sin(d))) + (getHeight() / 2);
                        int c4 = (int) of1.c(24.0f, resources);
                        int i6 = c4 / 2;
                        aVar.b.setBounds(cos - i6, sin - i6, (cos + c4) - i6, (sin + c4) - i6);
                        aVar.b.draw(canvas);
                        i4 = i + 1;
                        size = i2;
                        i3 = 0;
                        f = 50.0f;
                    }
                }
                i = i4;
                i2 = size;
                i4 = i + 1;
                size = i2;
                i3 = 0;
                f = 50.0f;
            }
        }

        @Override // android.view.View
        protected void onMeasure(int i, int i2) {
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            if (size >= size2) {
                size = size2;
            }
            Resources resources = getResources();
            if (resources != null) {
                size = (int) of1.c(240.0f, resources);
            }
            setMeasuredDimension(size, size);
        }

        @Override // android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            int i;
            a aVar;
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.w = f(motionEvent.getX(), motionEvent.getY());
                invalidate();
                return true;
            }
            if (actionMasked != 1) {
                if (actionMasked != 3) {
                    return true;
                }
                this.w = -1;
                invalidate();
                return true;
            }
            if (g.this.n != null && this.w == f(motionEvent.getX(), motionEvent.getY()) && (i = this.w) >= 0 && i < this.m.size() && (aVar = (a) this.m.get(this.w)) != null) {
                g.this.n.a(aVar.c);
            }
            this.w = -1;
            g.this.dismiss();
            return true;
        }
    }

    public g(Activity activity) {
        super(-2, -2);
        this.m = null;
        this.n = null;
        setFocusable(true);
        setOutsideTouchable(true);
        setContentView(new c(activity));
        setAnimationStyle(0);
        setBackgroundDrawable(new ColorDrawable(android.R.color.transparent));
        setOnDismissListener(this);
        this.m = activity;
    }

    static boolean a() {
        return o;
    }

    public void b(b bVar) {
        this.n = bVar;
    }

    public void c(Resources resources, View view, float f, float f2) {
        o = true;
        int c2 = (int) (f - (resources == null ? 0.0f : of1.c(120.0f, resources)));
        int height = (int) ((f2 - view.getHeight()) - (resources != null ? of1.c(120.0f, resources) : 0.0f));
        Activity activity = this.m;
        if (activity instanceof MetaTraderBaseActivity) {
            ((MetaTraderBaseActivity) activity).x0(this, view, c2, height);
        }
        InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 2);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public void onDismiss() {
        o = false;
    }
}
