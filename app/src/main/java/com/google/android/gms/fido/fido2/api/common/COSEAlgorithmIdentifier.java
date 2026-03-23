package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.kw1;
import defpackage.pg0;
import defpackage.sp1;
import defpackage.w22;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class COSEAlgorithmIdentifier implements Parcelable {
    public static final Parcelable.Creator<COSEAlgorithmIdentifier> CREATOR = new v();
    private final com.google.android.gms.fido.fido2.api.common.a m;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a extends Exception {
        public a(int i) {
            super("Algorithm with COSE value " + i + " not supported");
        }
    }

    COSEAlgorithmIdentifier(com.google.android.gms.fido.fido2.api.common.a aVar) {
        this.m = (com.google.android.gms.fido.fido2.api.common.a) kw1.l(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static COSEAlgorithmIdentifier a(int i) {
        w22 w22Var;
        if (i == w22.LEGACY_RS1.a()) {
            w22Var = w22.RS1;
        } else {
            w22[] values = w22.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (w22 w22Var2 : pg0.values()) {
                        if (w22Var2.a() == i) {
                            w22Var = w22Var2;
                        }
                    }
                    throw new a(i);
                }
                w22 w22Var3 = values[i2];
                if (w22Var3.a() == i) {
                    w22Var = w22Var3;
                    break;
                }
                i2++;
            }
        }
        return new COSEAlgorithmIdentifier(w22Var);
    }

    public int b() {
        return this.m.a();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof COSEAlgorithmIdentifier) && this.m.a() == ((COSEAlgorithmIdentifier) obj).m.a();
    }

    public int hashCode() {
        return sp1.b(this.m);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.m.a());
    }
}
