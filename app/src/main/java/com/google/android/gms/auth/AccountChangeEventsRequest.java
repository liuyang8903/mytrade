package com.google.android.gms.auth;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class AccountChangeEventsRequest extends AbstractSafeParcelable {
    public static final Parcelable.Creator<AccountChangeEventsRequest> CREATOR = new b();
    final int m;
    int n;
    String o;
    Account p;

    AccountChangeEventsRequest(int i, int i2, String str, Account account) {
        this.m = i;
        this.n = i2;
        this.o = str;
        if (account != null || TextUtils.isEmpty(str)) {
            this.p = account;
        } else {
            this.p = new Account(str, "com.google");
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        z72.l(parcel, 2, this.n);
        z72.t(parcel, 3, this.o, false);
        z72.r(parcel, 4, this.p, i, false);
        z72.b(parcel, a);
    }
}
