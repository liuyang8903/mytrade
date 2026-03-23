package com.google.android.material.datepicker;

import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import defpackage.o12;
import defpackage.w12;
import java.util.Calendar;
import java.util.Locale;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
class g extends BaseAdapter {
    private static final int p;
    private final Calendar m;
    private final int n;
    private final int o;

    static {
        p = Build.VERSION.SDK_INT >= 26 ? 4 : 1;
    }

    public g() {
        Calendar r = p.r();
        this.m = r;
        this.n = r.getMaximum(7);
        this.o = r.getFirstDayOfWeek();
    }

    private int c(int i) {
        int i2 = i + this.o;
        int i3 = this.n;
        return i2 > i3 ? i2 - i3 : i2;
    }

    @Override // android.widget.Adapter
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Integer getItem(int i) {
        if (i >= this.n) {
            return null;
        }
        return Integer.valueOf(c(i));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.n;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        TextView textView = (TextView) view;
        if (view == null) {
            textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(o12.u, viewGroup, false);
        }
        this.m.set(7, c(i));
        textView.setText(this.m.getDisplayName(7, p, textView.getResources().getConfiguration().locale));
        textView.setContentDescription(String.format(viewGroup.getContext().getString(w12.B), this.m.getDisplayName(7, 2, Locale.getDefault())));
        return textView;
    }

    public g(int i) {
        Calendar r = p.r();
        this.m = r;
        this.n = r.getMaximum(7);
        this.o = i;
    }
}
