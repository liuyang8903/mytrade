package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import defpackage.az2;
import defpackage.b0;
import defpackage.b12;
import defpackage.ix2;
import defpackage.j1;
import defpackage.jt1;
import java.util.Calendar;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {
    private final Calendar m;
    private final boolean n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends b0 {
        a() {
        }

        @Override // defpackage.b0
        public void g(View view, j1 j1Var) {
            super.g(view, j1Var);
            j1Var.q0(null);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void a(int i, Rect rect) {
        if (i == 33) {
            setSelection(getAdapter().o());
        } else if (i == 130) {
            setSelection(getAdapter().c());
        } else {
            super.onFocusChanged(true, i, rect);
        }
    }

    private View c(int i) {
        return getChildAt(i - getFirstVisiblePosition());
    }

    private static int d(View view) {
        return view.getLeft() + (view.getWidth() / 2);
    }

    private static boolean e(Long l, Long l2, Long l3, Long l4) {
        return l == null || l2 == null || l3 == null || l4 == null || l3.longValue() > l2.longValue() || l4.longValue() < l.longValue();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    /* renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public k getAdapter2() {
        return (k) super.getAdapter();
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getAdapter().notifyDataSetChanged();
    }

    @Override // android.view.View
    protected final void onDraw(Canvas canvas) {
        int a2;
        int d;
        int a3;
        int d2;
        int i;
        int i2;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        k adapter = materialCalendarGridView.getAdapter();
        DateSelector dateSelector = adapter.n;
        b bVar = adapter.p;
        int max = Math.max(adapter.c(), materialCalendarGridView.getFirstVisiblePosition());
        int min = Math.min(adapter.o(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(max);
        Long item2 = adapter.getItem(min);
        Iterator it = dateSelector.r().iterator();
        while (it.hasNext()) {
            jt1 jt1Var = (jt1) it.next();
            Object obj = jt1Var.a;
            if (obj == null) {
                materialCalendarGridView = this;
            } else if (jt1Var.b != null) {
                Long l = (Long) obj;
                long longValue = l.longValue();
                Long l2 = (Long) jt1Var.b;
                long longValue2 = l2.longValue();
                if (!e(item, item2, l, l2)) {
                    boolean o = az2.o(materialCalendarGridView);
                    if (longValue < item.longValue()) {
                        d = adapter.j(max) ? 0 : !o ? materialCalendarGridView.c(max - 1).getRight() : materialCalendarGridView.c(max - 1).getLeft();
                        a2 = max;
                    } else {
                        materialCalendarGridView.m.setTimeInMillis(longValue);
                        a2 = adapter.a(materialCalendarGridView.m.get(5));
                        d = d(materialCalendarGridView.c(a2));
                    }
                    if (longValue2 > item2.longValue()) {
                        d2 = adapter.k(min) ? materialCalendarGridView.getWidth() : !o ? materialCalendarGridView.c(min).getRight() : materialCalendarGridView.c(min).getLeft();
                        a3 = min;
                    } else {
                        materialCalendarGridView.m.setTimeInMillis(longValue2);
                        a3 = adapter.a(materialCalendarGridView.m.get(5));
                        d2 = d(materialCalendarGridView.c(a3));
                    }
                    int itemId = (int) adapter.getItemId(a2);
                    int i3 = max;
                    int i4 = min;
                    int itemId2 = (int) adapter.getItemId(a3);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        k kVar = adapter;
                        int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                        View c = materialCalendarGridView.c(numColumns);
                        int top = c.getTop() + bVar.a.c();
                        Iterator it2 = it;
                        int bottom = c.getBottom() - bVar.a.b();
                        if (o) {
                            int i5 = a3 > numColumns2 ? 0 : d2;
                            int width = numColumns > a2 ? getWidth() : d;
                            i = i5;
                            i2 = width;
                        } else {
                            i = numColumns > a2 ? 0 : d;
                            i2 = a3 > numColumns2 ? getWidth() : d2;
                        }
                        canvas.drawRect(i, top, i2, bottom, bVar.h);
                        itemId++;
                        materialCalendarGridView = this;
                        adapter = kVar;
                        it = it2;
                    }
                    materialCalendarGridView = this;
                    max = i3;
                    min = i4;
                }
            }
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        if (z) {
            a(i, rect);
        } else {
            super.onFocusChanged(false, i, rect);
        }
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!super.onKeyDown(i, keyEvent)) {
            return false;
        }
        if (getSelectedItemPosition() == -1 || getSelectedItemPosition() >= getAdapter().c()) {
            return true;
        }
        if (19 != i) {
            return false;
        }
        setSelection(getAdapter().c());
        return true;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.n) {
            super.onMeasure(i, i2);
            return;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(16777215, Integer.MIN_VALUE));
        getLayoutParams().height = getMeasuredHeight();
    }

    @Override // android.widget.GridView, android.widget.AdapterView
    public void setSelection(int i) {
        if (i < getAdapter().c()) {
            super.setSelection(getAdapter().c());
        } else {
            super.setSelection(i);
        }
    }

    public MaterialCalendarGridView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.m = p.r();
        if (i.R2(getContext())) {
            setNextFocusLeftId(b12.a);
            setNextFocusRightId(b12.d);
        }
        this.n = i.T2(getContext());
        ix2.q0(this, new a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof k)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), k.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
