package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.b12;
import defpackage.c02;
import defpackage.ea0;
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
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new b();
    private CharSequence m;
    private Long n;
    private SimpleDateFormat o;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends e {
        final /* synthetic */ wq1 u;
        final /* synthetic */ TextInputLayout v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, wq1 wq1Var, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.u = wq1Var;
            this.v = textInputLayout2;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            SingleDateSelector.this.m = this.v.getError();
            this.u.a();
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l) {
            if (l == null) {
                SingleDateSelector.this.e();
            } else {
                SingleDateSelector.this.b0(l.longValue());
            }
            SingleDateSelector.this.m = null;
            this.u.b(SingleDateSelector.this.X());
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements Parcelable.Creator {
        b() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector createFromParcel(Parcel parcel) {
            SingleDateSelector singleDateSelector = new SingleDateSelector();
            singleDateSelector.n = (Long) parcel.readValue(Long.class.getClassLoader());
            return singleDateSelector;
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SingleDateSelector[] newArray(int i) {
            return new SingleDateSelector[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e() {
        this.n = null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String I(Context context) {
        Resources resources = context.getResources();
        Long l = this.n;
        return resources.getString(w12.x, l == null ? resources.getString(w12.y) : f.m(l.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int L(Context context) {
        return tc1.d(context, c02.N, i.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean P() {
        return this.n != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection V() {
        ArrayList arrayList = new ArrayList();
        Long l = this.n;
        if (l != null) {
            arrayList.add(l);
        }
        return arrayList;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void b0(long j) {
        this.n = Long.valueOf(j);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String d(Context context) {
        Resources resources = context.getResources();
        Long l = this.n;
        if (l == null) {
            return resources.getString(w12.A);
        }
        return resources.getString(w12.z, f.m(l.longValue()));
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: f, reason: merged with bridge method [inline-methods] */
    public Long X() {
        return this.n;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection r() {
        return new ArrayList();
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View s(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, wq1 wq1Var) {
        View inflate = layoutInflater.inflate(o12.C, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(b12.J);
        EditText editText = textInputLayout.getEditText();
        if (vb1.b()) {
            editText.setInputType(17);
        }
        SimpleDateFormat simpleDateFormat = this.o;
        boolean z = simpleDateFormat != null;
        if (!z) {
            simpleDateFormat = p.g();
        }
        SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
        String pattern = z ? simpleDateFormat2.toPattern() : p.h(inflate.getResources(), simpleDateFormat2);
        textInputLayout.setPlaceholderText(pattern);
        Long l = this.n;
        if (l != null) {
            editText.setText(simpleDateFormat2.format(l));
        }
        editText.addTextChangedListener(new a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints, wq1Var, textInputLayout));
        ea0.c(editText);
        return inflate;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.n);
    }
}
