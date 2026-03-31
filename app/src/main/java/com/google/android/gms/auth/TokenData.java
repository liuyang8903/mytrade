package com.google.android.gms.auth;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import defpackage.x42;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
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
        this.n = x42.f(str);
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
        return TextUtils.equals(this.n, tokenData.n) && rx1.a(this.o, tokenData.o) && this.p == tokenData.p && this.q == tokenData.q && rx1.a(this.r, tokenData.r) && rx1.a(this.s, tokenData.s);
    }

    public final int hashCode() {
        return rx1.b(this.n, this.o, Boolean.valueOf(this.p), Boolean.valueOf(this.q), this.r, this.s);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.t(parcel, 2, this.n, false);
        pi2.p(parcel, 3, this.o, false);
        pi2.c(parcel, 4, this.p);
        pi2.c(parcel, 5, this.q);
        pi2.v(parcel, 6, this.r, false);
        pi2.t(parcel, 7, this.s, false);
        pi2.b(parcel, a);
    }
}
