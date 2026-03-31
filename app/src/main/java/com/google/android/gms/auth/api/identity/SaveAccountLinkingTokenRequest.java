package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.pi2;
import defpackage.rx1;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class SaveAccountLinkingTokenRequest extends AbstractSafeParcelable implements ReflectedParcelable {
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = new k();
    private final PendingIntent m;
    private final String n;
    private final String o;
    private final List p;
    private final String q;
    private final int r;

    SaveAccountLinkingTokenRequest(PendingIntent pendingIntent, String str, String str2, List list, String str3, int i) {
        this.m = pendingIntent;
        this.n = str;
        this.o = str2;
        this.p = list;
        this.q = str3;
        this.r = i;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SaveAccountLinkingTokenRequest)) {
            return false;
        }
        SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (SaveAccountLinkingTokenRequest) obj;
        List list = this.p;
        int size = list.size();
        List list2 = saveAccountLinkingTokenRequest.p;
        return size == list2.size() && list.containsAll(list2) && rx1.a(this.m, saveAccountLinkingTokenRequest.m) && rx1.a(this.n, saveAccountLinkingTokenRequest.n) && rx1.a(this.o, saveAccountLinkingTokenRequest.o) && rx1.a(this.q, saveAccountLinkingTokenRequest.q) && this.r == saveAccountLinkingTokenRequest.r;
    }

    public int hashCode() {
        return rx1.b(this.m, this.n, this.o, this.p, this.q);
    }

    public PendingIntent m0() {
        return this.m;
    }

    public List n0() {
        return this.p;
    }

    public String o0() {
        return this.o;
    }

    public String p0() {
        return this.n;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.r(parcel, 1, m0(), i, false);
        pi2.t(parcel, 2, p0(), false);
        pi2.t(parcel, 3, o0(), false);
        pi2.v(parcel, 4, n0(), false);
        pi2.t(parcel, 5, this.q, false);
        pi2.l(parcel, 6, this.r);
        pi2.b(parcel, a);
    }
}
