package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.sp1;
import defpackage.z72;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class TokenData extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<TokenData> CREATOR = new d();
    final int m;
    private final String n;
    private final Long o;
    private final boolean p;
    private final boolean q;
    private final List r;
    private final String s;

    TokenData(int i, String str, Long l, boolean z, boolean z2, List list, String str2) {
        this.m = i;
        this.n = kw1.f(str);
        this.o = l;
        this.p = z;
        this.q = z2;
        this.r = list;
        this.s = str2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TokenData)) {
            return false;
        }
        TokenData tokenData = (TokenData) obj;
        return TextUtils.equals(this.n, tokenData.n) && sp1.a(this.o, tokenData.o) && this.p == tokenData.p && this.q == tokenData.q && sp1.a(this.r, tokenData.r) && sp1.a(this.s, tokenData.s);
    }

    public final int hashCode() {
        return sp1.b(this.n, this.o, Boolean.valueOf(this.p), Boolean.valueOf(this.q), this.r, this.s);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        z72.t(parcel, 2, this.n, false);
        z72.p(parcel, 3, this.o, false);
        z72.c(parcel, 4, this.p);
        z72.c(parcel, 5, this.q);
        z72.v(parcel, 6, this.r, false);
        z72.t(parcel, 7, this.s, false);
        z72.b(parcel, a);
    }
}
