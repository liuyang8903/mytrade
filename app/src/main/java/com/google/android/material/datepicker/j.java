package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import defpackage.wq1;
import java.util.Iterator;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class j<S> extends m {
    private int q0;
    private DateSelector r0;
    private CalendarConstraints s0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends wq1 {
        a() {
        }

        @Override // defpackage.wq1
        public void a() {
            Iterator it = j.this.p0.iterator();
            while (it.hasNext()) {
                ((wq1) it.next()).a();
            }
        }

        @Override // defpackage.wq1
        public void b(Object obj) {
            Iterator it = j.this.p0.iterator();
            while (it.hasNext()) {
                ((wq1) it.next()).b(obj);
            }
        }
    }

    static j m2(DateSelector dateSelector, int i, CalendarConstraints calendarConstraints) {
        j jVar = new j();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", i);
        bundle.putParcelable("DATE_SELECTOR_KEY", dateSelector);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        jVar.X1(bundle);
        return jVar;
    }

    @Override // androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        if (bundle == null) {
            bundle = L();
        }
        this.q0 = bundle.getInt("THEME_RES_ID_KEY");
        this.r0 = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.s0 = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.r0.s(layoutInflater.cloneInContext(new ContextThemeWrapper(N(), this.q0)), viewGroup, bundle, this.s0, new a());
    }

    @Override // androidx.fragment.app.Fragment
    public void k1(Bundle bundle) {
        super.k1(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.q0);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.r0);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.s0);
    }
}
