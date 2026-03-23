package defpackage;

import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import defpackage.qu0;
import java.util.Calendar;
import net.metaquotes.metatrader4.R;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class ou0 implements View.OnTouchListener {
    private long m;
    private final Guideline n;
    private final View o;
    private final boolean s;
    private float p = 0.0f;
    private float q = 0.0f;
    private float r = 0.0f;
    private float t = 0.01f;
    private float u = 100.0f;

    public ou0(Guideline guideline, View view, boolean z) {
        this.n = guideline;
        this.o = view;
        this.s = z;
    }

    private float f(MotionEvent motionEvent, boolean z) {
        if (this.s) {
            return this.r + ((motionEvent.getRawY() - this.p) / this.o.getMeasuredHeight());
        }
        return this.r + ((z ? this.q - motionEvent.getRawX() : motionEvent.getRawX() - this.q) / this.o.getMeasuredWidth());
    }

    public float a() {
        return ((ConstraintLayout.LayoutParams) this.n.getLayoutParams()).c;
    }

    public qu0 b() {
        return new qu0.c(c().c);
    }

    protected ConstraintLayout.LayoutParams c() {
        return (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
    }

    public float d() {
        return this.u;
    }

    public float e() {
        return this.t;
    }

    public void h(float f) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
        layoutParams.c = f;
        this.n.setLayoutParams(layoutParams);
    }

    protected void i(ConstraintLayout.LayoutParams layoutParams) {
        this.n.setLayoutParams(layoutParams);
    }

    public void j(float f) {
        this.u = f;
    }

    public void k(float f) {
        this.t = f;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            if (view != null && view.isClickable()) {
                view.setBackgroundResource(R.color.drawer_background_other);
            }
            this.m = Calendar.getInstance().getTimeInMillis();
            this.p = motionEvent.getRawY();
            this.q = motionEvent.getRawX();
            this.r = ((ConstraintLayout.LayoutParams) this.n.getLayoutParams()).c;
            return true;
        }
        if (actionMasked != 1) {
            if (actionMasked != 2) {
                return false;
            }
            float f = f(motionEvent, ix2.C(view) == 1);
            float e = e();
            float d = d();
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.n.getLayoutParams();
            layoutParams.c = Math.min(Math.max(f, e), d);
            this.n.setLayoutParams(layoutParams);
            return true;
        }
        if (view != null && view.isClickable()) {
            view.setBackground(null);
            this.o.invalidate();
        }
        if (Calendar.getInstance().getTimeInMillis() - this.m > 200 || view == null || !view.isClickable()) {
            g();
        } else {
            view.performClick();
        }
        return true;
    }

    protected void g() {
    }
}
