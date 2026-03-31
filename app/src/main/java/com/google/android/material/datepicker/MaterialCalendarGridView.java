package com.google.android.material.datepicker;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.GridView;
import android.widget.ListAdapter;
import defpackage.ab3;
import defpackage.c1;
import defpackage.e0;
import defpackage.j12;
import defpackage.la2;
import defpackage.vc3;
import java.util.Calendar;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class MaterialCalendarGridView extends GridView {
    private final Calendar m;
    private final boolean n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends e0 {
        a() {
        }

        @Override // defpackage.e0
        public void g(View view, c1 c1Var) {
            super.g(view, c1Var);
            c1Var.w0(null);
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
        int width;
        int i;
        MaterialCalendarGridView materialCalendarGridView = this;
        super.onDraw(canvas);
        k adapter = materialCalendarGridView.getAdapter();
        DateSelector dateSelector = adapter.n;
        b bVar = adapter.p;
        int max = Math.max(adapter.c(), materialCalendarGridView.getFirstVisiblePosition());
        int min = Math.min(adapter.o(), materialCalendarGridView.getLastVisiblePosition());
        Long item = adapter.getItem(max);
        Long item2 = adapter.getItem(min);
        for (j12 j12Var : dateSelector.w()) {
            Object obj = j12Var.a;
            if (obj == null) {
                materialCalendarGridView = this;
            } else if (j12Var.b != null) {
                Long l = (Long) obj;
                long longValue = l.longValue();
                Long l2 = (Long) j12Var.b;
                long longValue2 = l2.longValue();
                if (!e(item, item2, l, l2)) {
                    boolean m = vc3.m(materialCalendarGridView);
                    if (longValue < item.longValue()) {
                        d = adapter.j(max) ? 0 : !m ? materialCalendarGridView.c(max - 1).getRight() : materialCalendarGridView.c(max - 1).getLeft();
                        a2 = max;
                    } else {
                        materialCalendarGridView.m.setTimeInMillis(longValue);
                        a2 = adapter.a(materialCalendarGridView.m.get(5));
                        d = d(materialCalendarGridView.c(a2));
                    }
                    if (longValue2 > item2.longValue()) {
                        d2 = adapter.k(min) ? materialCalendarGridView.getWidth() : !m ? materialCalendarGridView.c(min).getRight() : materialCalendarGridView.c(min).getLeft();
                        a3 = min;
                    } else {
                        materialCalendarGridView.m.setTimeInMillis(longValue2);
                        a3 = adapter.a(materialCalendarGridView.m.get(5));
                        d2 = d(materialCalendarGridView.c(a3));
                    }
                    int itemId = (int) adapter.getItemId(a2);
                    int i2 = max;
                    int i3 = min;
                    int itemId2 = (int) adapter.getItemId(a3);
                    while (itemId <= itemId2) {
                        int numColumns = materialCalendarGridView.getNumColumns() * itemId;
                        int numColumns2 = (numColumns + materialCalendarGridView.getNumColumns()) - 1;
                        View c = materialCalendarGridView.c(numColumns);
                        int top = c.getTop() + bVar.a.c();
                        k kVar = adapter;
                        int bottom = c.getBottom() - bVar.a.b();
                        if (m) {
                            int i4 = a3 > numColumns2 ? 0 : d2;
                            width = numColumns > a2 ? getWidth() : d;
                            i = i4;
                        } else {
                            i = numColumns > a2 ? 0 : d;
                            width = a3 > numColumns2 ? getWidth() : d2;
                        }
                        canvas.drawRect(i, top, width, bottom, bVar.h);
                        itemId++;
                        materialCalendarGridView = this;
                        adapter = kVar;
                    }
                    materialCalendarGridView = this;
                    max = i2;
                    min = i3;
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
        int selectedItemPosition = getSelectedItemPosition();
        if (selectedItemPosition == -1 || (selectedItemPosition >= getAdapter().c() && selectedItemPosition <= getAdapter().o())) {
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
        if (i.O2(getContext())) {
            setNextFocusLeftId(la2.a);
            setNextFocusRightId(la2.d);
        }
        this.n = i.Q2(getContext());
        ab3.j0(this, new a());
    }

    @Override // android.widget.AdapterView
    public final void setAdapter(ListAdapter listAdapter) {
        if (!(listAdapter instanceof k)) {
            throw new IllegalArgumentException(String.format("%1$s must have its Adapter set to a %2$s", MaterialCalendarGridView.class.getCanonicalName(), k.class.getCanonicalName()));
        }
        super.setAdapter(listAdapter);
    }
}
