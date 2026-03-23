package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.b12;
import defpackage.c02;
import defpackage.ea0;
import defpackage.jt1;
import defpackage.o02;
import defpackage.o12;
import defpackage.tc1;
import defpackage.vb1;
import defpackage.w12;
import defpackage.wq1;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class RangeDateSelector implements DateSelector<jt1> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new c();
    private CharSequence m;
    private String n;
    private final String o = " ";
    private Long p = null;
    private Long q = null;
    private Long r = null;
    private Long s = null;
    private SimpleDateFormat t;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends e {
        final /* synthetic */ TextInputLayout u;
        final /* synthetic */ TextInputLayout v;
        final /* synthetic */ wq1 w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, wq1 wq1Var) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.u = textInputLayout2;
            this.v = textInputLayout3;
            this.w = wq1Var;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.r = null;
            RangeDateSelector.this.l(this.u, this.v, this.w);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l) {
            RangeDateSelector.this.r = l;
            RangeDateSelector.this.l(this.u, this.v, this.w);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends e {
        final /* synthetic */ TextInputLayout u;
        final /* synthetic */ TextInputLayout v;
        final /* synthetic */ wq1 w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, wq1 wq1Var) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.u = textInputLayout2;
            this.v = textInputLayout3;
            this.w = wq1Var;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.s = null;
            RangeDateSelector.this.l(this.u, this.v, this.w);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l) {
            RangeDateSelector.this.s = l;
            RangeDateSelector.this.l(this.u, this.v, this.w);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements Parcelable.Creator {
        c() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector createFromParcel(Parcel parcel) {
            RangeDateSelector rangeDateSelector = new RangeDateSelector();
            rangeDateSelector.p = (Long) parcel.readValue(Long.class.getClassLoader());
            rangeDateSelector.q = (Long) parcel.readValue(Long.class.getClassLoader());
            return rangeDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public RangeDateSelector[] newArray(int i) {
            return new RangeDateSelector[i];
        }
    }

    private void g(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.n.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    private boolean i(long j, long j2) {
        return j <= j2;
    }

    private void j(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.n);
        textInputLayout2.setError(" ");
    }

    private void k(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.m = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.m = null;
        } else {
            this.m = textInputLayout2.getError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, wq1 wq1Var) {
        Long l = this.r;
        if (l == null || this.s == null) {
            g(textInputLayout, textInputLayout2);
            wq1Var.a();
        } else if (i(l.longValue(), this.s.longValue())) {
            this.p = this.r;
            this.q = this.s;
            wq1Var.b(X());
        } else {
            j(textInputLayout, textInputLayout2);
            wq1Var.a();
        }
        k(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String I(Context context) {
        Resources resources = context.getResources();
        jt1 a2 = f.a(this.p, this.q);
        Object obj = a2.a;
        String string = obj == null ? resources.getString(w12.y) : (String) obj;
        Object obj2 = a2.b;
        return resources.getString(w12.w, string, obj2 == null ? resources.getString(w12.y) : (String) obj2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int L(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return tc1.d(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(o02.v0) ? c02.N : c02.L, i.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean P() {
        Long l = this.p;
        return (l == null || this.q == null || !i(l.longValue(), this.q.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection V() {
        ArrayList arrayList = new ArrayList();
        Long l = this.p;
        if (l != null) {
            arrayList.add(l);
        }
        Long l2 = this.q;
        if (l2 != null) {
            arrayList.add(l2);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void b0(long j) {
        Long l = this.p;
        if (l == null) {
            this.p = Long.valueOf(j);
        } else if (this.q == null && i(l.longValue(), j)) {
            this.q = Long.valueOf(j);
        } else {
            this.q = null;
            this.p = Long.valueOf(j);
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String d(Context context) {
        Resources resources = context.getResources();
        Long l = this.p;
        if (l == null && this.q == null) {
            return resources.getString(w12.N);
        }
        Long l2 = this.q;
        if (l2 == null) {
            return resources.getString(w12.L, f.c(l.longValue()));
        }
        if (l == null) {
            return resources.getString(w12.K, f.c(l2.longValue()));
        }
        jt1 a2 = f.a(l, l2);
        return resources.getString(w12.M, a2.a, a2.b);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public jt1 X() {
        return new jt1(this.p, this.q);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection r() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new jt1(this.p, this.q));
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View s(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, wq1 wq1Var) {
        View inflate = layoutInflater.inflate(o12.D, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(b12.L);
        TextInputLayout textInputLayout2 = (TextInputLayout) inflate.findViewById(b12.K);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        if (vb1.b()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.n = inflate.getResources().getString(w12.G);
        SimpleDateFormat simpleDateFormat = this.t;
        boolean z = simpleDateFormat != null;
        if (!z) {
            simpleDateFormat = p.g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        Long l = this.p;
        if (l != null) {
            editText.setText(simpleDateFormat2.format(l));
            this.r = this.p;
        }
        Long l2 = this.q;
        if (l2 != null) {
            editText2.setText(simpleDateFormat2.format(l2));
            this.s = this.q;
        }
        String pattern = z ? simpleDateFormat2.toPattern() : p.h(inflate.getResources(), simpleDateFormat2);
        textInputLayout.setPlaceholderText(pattern);
        textInputLayout2.setPlaceholderText(pattern);
        editText.addTextChangedListener(new a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, wq1Var));
        editText2.addTextChangedListener(new b(pattern, simpleDateFormat2, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, wq1Var));
        ea0.c(editText, editText2);
        return inflate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.p);
        parcel.writeValue(this.q);
    }
}
