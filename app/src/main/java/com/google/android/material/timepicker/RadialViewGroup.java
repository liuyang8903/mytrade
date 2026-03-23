package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import defpackage.b12;
import defpackage.ix2;
import defpackage.j22;
import defpackage.nd1;
import defpackage.o12;
import defpackage.z32;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class RadialViewGroup extends ConstraintLayout {
    private final Runnable J;
    private int K;
    private nd1 L;

    public RadialViewGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private Drawable A() {
        nd1 nd1Var = new nd1();
        this.L = nd1Var;
        nd1Var.Z(new z32(0.5f));
        this.L.b0(ColorStateList.valueOf(-1));
        return this.L;
    }

    private static boolean E(View view) {
        return "skip".equals(view.getTag());
    }

    private void G() {
        Handler handler = getHandler();
        if (handler != null) {
            handler.removeCallbacks(this.J);
            handler.post(this.J);
        }
    }

    private void z(List list, androidx.constraintlayout.widget.c cVar, int i) {
        Iterator it = list.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            cVar.k(((View) it.next()).getId(), b12.c, i, f);
            f += 360.0f / list.size();
        }
    }

    int B(int i) {
        return i == 2 ? Math.round(this.K * 0.66f) : this.K;
    }

    public int C() {
        return this.K;
    }

    public void D(int i) {
        this.K = i;
        F();
    }

    protected void F() {
        androidx.constraintlayout.widget.c cVar = new androidx.constraintlayout.widget.c();
        cVar.i(this);
        HashMap hashMap = new HashMap();
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getId() != b12.c && !E(childAt)) {
                int i2 = (Integer) childAt.getTag(b12.m);
                if (i2 == null) {
                    i2 = 1;
                }
                if (!hashMap.containsKey(i2)) {
                    hashMap.put(i2, new ArrayList());
                }
                ((List) hashMap.get(i2)).add(childAt);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            z((List) entry.getValue(), cVar, B(((Integer) entry.getKey()).intValue()));
        }
        cVar.d(this);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i, layoutParams);
        if (view.getId() == -1) {
            view.setId(ix2.m());
        }
        G();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        F();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        G();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.L.b0(ColorStateList.valueOf(i));
    }

    public RadialViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        LayoutInflater.from(context).inflate(o12.o, this);
        ix2.u0(this, A());
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j22.l8, i, 0);
        this.K = obtainStyledAttributes.getDimensionPixelSize(j22.m8, 0);
        this.J = new Runnable() { // from class: com.google.android.material.timepicker.c
            @Override // java.lang.Runnable
            public final void run() {
                RadialViewGroup.this.F();
            }
        };
        obtainStyledAttributes.recycle();
    }
}
