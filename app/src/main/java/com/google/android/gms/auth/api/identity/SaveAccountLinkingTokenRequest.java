package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.sp1;
import defpackage.z72;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public PendingIntent c0() {
        return this.m;
    }

    public List d0() {
        return this.p;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SaveAccountLinkingTokenRequest)) {
            return false;
        }
        SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (SaveAccountLinkingTokenRequest) obj;
        List list = this.p;
        int size = list.size();
        List list2 = saveAccountLinkingTokenRequest.p;
        return size == list2.size() && list.containsAll(list2) && sp1.a(this.m, saveAccountLinkingTokenRequest.m) && sp1.a(this.n, saveAccountLinkingTokenRequest.n) && sp1.a(this.o, saveAccountLinkingTokenRequest.o) && sp1.a(this.q, saveAccountLinkingTokenRequest.q) && this.r == saveAccountLinkingTokenRequest.r;
    }

    public String g0() {
        return this.o;
    }

    public String h0() {
        return this.n;
    }

    public int hashCode() {
        return sp1.b(this.m, this.n, this.o, this.p, this.q);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 1, c0(), i, false);
        z72.t(parcel, 2, h0(), false);
        z72.t(parcel, 3, g0(), false);
        z72.v(parcel, 4, d0(), false);
        z72.t(parcel, 5, this.q, false);
        z72.l(parcel, 6, this.r);
        z72.b(parcel, a);
    }
}
