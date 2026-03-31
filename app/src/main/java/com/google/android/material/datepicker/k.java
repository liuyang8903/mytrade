package com.google.android.material.datepicker;

import android.content.Context;
import android.widget.BaseAdapter;
import android.widget.TextView;
import defpackage.j12;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
class k extends BaseAdapter {
    static final int s = p.r().getMaximum(4);
    private static final int t = (p.r().getMaximum(5) + p.r().getMaximum(7)) - 1;
    final Month m;
    final DateSelector n;
    private Collection o;
    b p;
    final CalendarConstraints q;
    final DayViewDecorator r;

    k(Month month, DateSelector dateSelector, CalendarConstraints calendarConstraints, DayViewDecorator dayViewDecorator) {
        this.m = month;
        this.n = dateSelector;
        this.q = calendarConstraints;
        this.r = dayViewDecorator;
        this.o = dateSelector.b0();
    }

    private String d(Context context, long j) {
        return f.e(context, j, n(j), m(j), i(j));
    }

    private void h(Context context) {
        if (this.p == null) {
            this.p = new b(context);
        }
    }

    private boolean l(long j) {
        Iterator it = this.n.b0().iterator();
        while (it.hasNext()) {
            if (p.a(j) == p.a(((Long) it.next()).longValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean n(long j) {
        return p.p().getTimeInMillis() == j;
    }

    private void q(TextView textView, long j, int i) {
        boolean z;
        a aVar;
        if (textView == null) {
            return;
        }
        Context context = textView.getContext();
        String d = d(context, j);
        textView.setContentDescription(d);
        boolean T = this.q.g().T(j);
        if (T) {
            textView.setEnabled(true);
            z = l(j);
            textView.setSelected(z);
            aVar = z ? this.p.b : n(j) ? this.p.c : this.p.a;
        } else {
            z = false;
            textView.setEnabled(false);
            aVar = this.p.g;
        }
        boolean z2 = z;
        DayViewDecorator dayViewDecorator = this.r;
        if (dayViewDecorator == null || i == -1) {
            aVar.d(textView);
            return;
        }
        Month month = this.m;
        int i2 = month.o;
        int i3 = month.n;
        aVar.e(textView, dayViewDecorator.a(context, i2, i3, i, T, z2), this.r.g(context, i2, i3, i, T, z2));
        textView.setCompoundDrawables(this.r.c(context, i2, i3, i, T, z2), this.r.e(context, i2, i3, i, T, z2), this.r.d(context, i2, i3, i, T, z2), this.r.b(context, i2, i3, i, T, z2));
        textView.setContentDescription(this.r.f(context, i2, i3, i, T, z2, d));
    }

    private void r(MaterialCalendarGridView materialCalendarGridView, long j) {
        if (Month.f(j).equals(this.m)) {
            int k = this.m.k(j);
            q((TextView) materialCalendarGridView.getChildAt(materialCalendarGridView.getAdapter().a(k) - materialCalendarGridView.getFirstVisiblePosition()), j, k);
        }
    }

    int a(int i) {
        return c() + (i - 1);
    }

    int c() {
        return this.m.i(this.q.i());
    }

    @Override // android.widget.Adapter
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Long getItem(int i) {
        if (i < c() || i > o()) {
            return null;
        }
        return Long.valueOf(this.m.j(p(i)));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0064  */
    @Override // android.widget.Adapter
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.widget.TextView getView(int r6, android.view.View r7, android.view.ViewGroup r8) {
        /*
            r5 = this;
            android.content.Context r0 = r8.getContext()
            r5.h(r0)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
            r1 = 0
            if (r7 != 0) goto L1e
            android.content.Context r7 = r8.getContext()
            android.view.LayoutInflater r7 = android.view.LayoutInflater.from(r7)
            int r0 = defpackage.ya2.v
            android.view.View r7 = r7.inflate(r0, r8, r1)
            r0 = r7
            android.widget.TextView r0 = (android.widget.TextView) r0
        L1e:
            int r7 = r5.c()
            int r7 = r6 - r7
            if (r7 < 0) goto L54
            com.google.android.material.datepicker.Month r8 = r5.m
            int r2 = r8.q
            if (r7 < r2) goto L2d
            goto L54
        L2d:
            r2 = 1
            int r7 = r7 + r2
            r0.setTag(r8)
            android.content.res.Resources r8 = r0.getResources()
            android.content.res.Configuration r8 = r8.getConfiguration()
            java.util.Locale r8 = r8.locale
            java.lang.Integer r3 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r4 = new java.lang.Object[r2]
            r4[r1] = r3
            java.lang.String r3 = "%d"
            java.lang.String r8 = java.lang.String.format(r8, r3, r4)
            r0.setText(r8)
            r0.setVisibility(r1)
            r0.setEnabled(r2)
            goto L5d
        L54:
            r7 = 8
            r0.setVisibility(r7)
            r0.setEnabled(r1)
            r7 = -1
        L5d:
            java.lang.Long r6 = r5.getItem(r6)
            if (r6 != 0) goto L64
            return r0
        L64:
            long r1 = r6.longValue()
            r5.q(r0, r1, r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.datepicker.k.getView(int, android.view.View, android.view.ViewGroup):android.widget.TextView");
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return t;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i / this.m.p;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return true;
    }

    boolean i(long j) {
        Iterator it = this.n.w().iterator();
        while (it.hasNext()) {
            Object obj = ((j12) it.next()).b;
            if (obj != null && ((Long) obj).longValue() == j) {
                return true;
            }
        }
        return false;
    }

    boolean j(int i) {
        return i % this.m.p == 0;
    }

    boolean k(int i) {
        return (i + 1) % this.m.p == 0;
    }

    boolean m(long j) {
        Iterator it = this.n.w().iterator();
        while (it.hasNext()) {
            Object obj = ((j12) it.next()).a;
            if (obj != null && ((Long) obj).longValue() == j) {
                return true;
            }
        }
        return false;
    }

    int o() {
        return (c() + this.m.q) - 1;
    }

    int p(int i) {
        return (i - c()) + 1;
    }

    public void s(MaterialCalendarGridView materialCalendarGridView) {
        Iterator it = this.o.iterator();
        while (it.hasNext()) {
            r(materialCalendarGridView, ((Long) it.next()).longValue());
        }
        DateSelector dateSelector = this.n;
        if (dateSelector != null) {
            Iterator it2 = dateSelector.b0().iterator();
            while (it2.hasNext()) {
                r(materialCalendarGridView, ((Long) it2.next()).longValue());
            }
            this.o = this.n.b0();
        }
    }

    boolean t(int i) {
        return i >= c() && i <= o();
    }
}
