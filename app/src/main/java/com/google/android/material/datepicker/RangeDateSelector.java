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
import defpackage.ai1;
import defpackage.cc0;
import defpackage.gb2;
import defpackage.j12;
import defpackage.la2;
import defpackage.m92;
import defpackage.pi1;
import defpackage.xy1;
import defpackage.y92;
import defpackage.ya2;
import defpackage.yg1;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class RangeDateSelector implements DateSelector<j12> {
    public static final Parcelable.Creator<RangeDateSelector> CREATOR = new c();
    private CharSequence m;
    private String n;
    private final String o = " ";
    private Long p = null;
    private Long q = null;
    private Long r = null;
    private Long s = null;
    private SimpleDateFormat t;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a extends e {
        final /* synthetic */ TextInputLayout u;
        final /* synthetic */ TextInputLayout v;
        final /* synthetic */ xy1 w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, xy1 xy1Var) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.u = textInputLayout2;
            this.v = textInputLayout3;
            this.w = xy1Var;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.r = null;
            RangeDateSelector.this.k(this.u, this.v, this.w);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l) {
            RangeDateSelector.this.r = l;
            RangeDateSelector.this.k(this.u, this.v, this.w);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b extends e {
        final /* synthetic */ TextInputLayout u;
        final /* synthetic */ TextInputLayout v;
        final /* synthetic */ xy1 w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(String str, DateFormat dateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints, TextInputLayout textInputLayout2, TextInputLayout textInputLayout3, xy1 xy1Var) {
            super(str, dateFormat, textInputLayout, calendarConstraints);
            this.u = textInputLayout2;
            this.v = textInputLayout3;
            this.w = xy1Var;
        }

        @Override // com.google.android.material.datepicker.e
        void d() {
            RangeDateSelector.this.s = null;
            RangeDateSelector.this.k(this.u, this.v, this.w);
        }

        @Override // com.google.android.material.datepicker.e
        void e(Long l) {
            RangeDateSelector.this.s = l;
            RangeDateSelector.this.k(this.u, this.v, this.w);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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

    private void f(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (textInputLayout.getError() != null && this.n.contentEquals(textInputLayout.getError())) {
            textInputLayout.setError(null);
        }
        if (textInputLayout2.getError() == null || !" ".contentEquals(textInputLayout2.getError())) {
            return;
        }
        textInputLayout2.setError(null);
    }

    private boolean h(long j, long j2) {
        return j <= j2;
    }

    private void i(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        textInputLayout.setError(this.n);
        textInputLayout2.setError(" ");
    }

    private void j(TextInputLayout textInputLayout, TextInputLayout textInputLayout2) {
        if (!TextUtils.isEmpty(textInputLayout.getError())) {
            this.m = textInputLayout.getError();
        } else if (TextUtils.isEmpty(textInputLayout2.getError())) {
            this.m = null;
        } else {
            this.m = textInputLayout2.getError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k(TextInputLayout textInputLayout, TextInputLayout textInputLayout2, xy1 xy1Var) {
        Long l = this.r;
        if (l == null || this.s == null) {
            f(textInputLayout, textInputLayout2);
            xy1Var.a();
        } else if (h(l.longValue(), this.s.longValue())) {
            this.p = this.r;
            this.q = this.s;
            xy1Var.b(d0());
        } else {
            i(textInputLayout, textInputLayout2);
            xy1Var.a();
        }
        j(textInputLayout, textInputLayout2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String R(Context context) {
        Resources resources = context.getResources();
        j12 a2 = f.a(this.p, this.q);
        Object obj = a2.a;
        String string = obj == null ? resources.getString(gb2.z) : (String) obj;
        Object obj2 = a2.b;
        return resources.getString(gb2.x, string, obj2 == null ? resources.getString(gb2.z) : (String) obj2);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public int S(Context context) {
        Resources resources = context.getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return ai1.f(context, Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > resources.getDimensionPixelSize(y92.D0) ? m92.K : m92.I, i.class.getCanonicalName());
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public boolean V() {
        Long l = this.p;
        return (l == null || this.q == null || !h(l.longValue(), this.q.longValue())) ? false : true;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection b0() {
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

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.material.datepicker.DateSelector
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public j12 d0() {
        return new j12(this.p, this.q);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public void h0(long j) {
        Long l = this.p;
        if (l == null) {
            this.p = Long.valueOf(j);
        } else if (this.q == null && h(l.longValue(), j)) {
            this.q = Long.valueOf(j);
        } else {
            this.q = null;
            this.p = Long.valueOf(j);
        }
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public String t(Context context) {
        Resources resources = context.getResources();
        Long l = this.p;
        if (l == null && this.q == null) {
            return resources.getString(gb2.O);
        }
        Long l2 = this.q;
        if (l2 == null) {
            return resources.getString(gb2.M, f.c(l.longValue()));
        }
        if (l == null) {
            return resources.getString(gb2.L, f.c(l2.longValue()));
        }
        j12 a2 = f.a(l, l2);
        return resources.getString(gb2.N, a2.a, a2.b);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public Collection w() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new j12(this.p, this.q));
        return arrayList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeValue(this.p);
        parcel.writeValue(this.q);
    }

    @Override // com.google.android.material.datepicker.DateSelector
    public View x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle, CalendarConstraints calendarConstraints, xy1 xy1Var) {
        View inflate = layoutInflater.inflate(ya2.F, viewGroup, false);
        TextInputLayout textInputLayout = (TextInputLayout) inflate.findViewById(la2.K);
        TextInputLayout textInputLayout2 = (TextInputLayout) inflate.findViewById(la2.J);
        EditText editText = textInputLayout.getEditText();
        EditText editText2 = textInputLayout2.getEditText();
        Integer f = pi1.f(inflate.getContext(), m92.n);
        if (f != null) {
            editText.setHintTextColor(f.intValue());
            editText2.setHintTextColor(f.intValue());
        }
        if (yg1.b()) {
            editText.setInputType(17);
            editText2.setInputType(17);
        }
        this.n = inflate.getResources().getString(gb2.H);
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
        editText.addTextChangedListener(new a(pattern, simpleDateFormat2, textInputLayout, calendarConstraints, textInputLayout, textInputLayout2, xy1Var));
        editText2.addTextChangedListener(new b(pattern, simpleDateFormat2, textInputLayout2, calendarConstraints, textInputLayout, textInputLayout2, xy1Var));
        if (!cc0.a(inflate.getContext())) {
            cc0.d(editText, editText2);
        }
        return inflate;
    }
}
