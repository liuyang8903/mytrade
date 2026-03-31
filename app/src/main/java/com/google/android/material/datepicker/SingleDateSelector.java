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
import defpackage.ai1;
import defpackage.cc0;
import defpackage.gb2;
import defpackage.la2;
import defpackage.m92;
import defpackage.pi1;
import defpackage.xy1;
import defpackage.ya2;
import defpackage.yg1;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SingleDateSelector implements DateSelector<Long> {
    public static final Parcelable.Creator<SingleDateSelector> CREATOR = new b();
    private CharSequence m;
    private Long n;
    private SimpleDateFormat o;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends e {
        final /* synthetic */ xy1 u;
        final /* synthetic */ TextInputLayout v;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, xy1 xy1Var, TextInputLayout textInputLayout2) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.u = xy1Var;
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
                SingleDateSelector.this.d();
            } else {
                SingleDateSelector.this.h0(l.longValue());
            }
            SingleDateSelector.this.m = null;
            this.u.b(SingleDateSelector.this.d0());
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
    public void d() {
        this.n = null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String R(Context context) {
        Resources resources = context.getResources();
        Long l = this.n;
        return resources.getString(gb2.y, l == null ? resources.getString(gb2.z) : f.m(l.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int S(Context context) {
        return ai1.f(context, m92.K, i.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean V() {
        return this.n != null;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection b0() {
        ArrayList arrayList = new ArrayList();
        Long l = this.n;
        if (l != null) {
            arrayList.add(l);
        }
        return arrayList;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public Long d0() {
        return this.n;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void h0(long j) {
        this.n = Long.valueOf(j);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String t(Context context) {
        Resources resources = context.getResources();
        Long l = this.n;
        if (l == null) {
            return resources.getString(gb2.B);
        }
        return resources.getString(gb2.A, f.m(l.longValue()));
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection w() {
        return new ArrayList();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.n);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, xy1 xy1Var) {
        View inflate = layoutInflater.inflate(ya2.E, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(la2.I);
        EditText editText = textInputLayout.getEditText();
        Integer f = pi1.f(inflate.getContext(), m92.n);
        if (f != null) {
            editText.setHintTextColor(f.intValue());
        }
        if (yg1.b()) {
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
        editText.addTextChangedListener(new a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints, xy1Var, textInputLayout));
        if (!cc0.a(inflate.getContext())) {
            cc0.d(editText);
        }
        return inflate;
    }
}
