package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.gc2;
import defpackage.rx1;
import defpackage.ui0;
import defpackage.x42;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class COSEAlgorithmIdentifier implements Parcelable {
    public static final Parcelable.Creator<COSEAlgorithmIdentifier> CREATOR = new v();
    private final com.google.android.gms.fido.fido2.api.common.a m;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class a extends Exception {
        public a(int i) {
            super("Algorithm with COSE value " + i + " not supported");
        }
    }

    COSEAlgorithmIdentifier(com.google.android.gms.fido.fido2.api.common.a aVar) {
        this.m = (com.google.android.gms.fido.fido2.api.common.a) x42.l(aVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static COSEAlgorithmIdentifier a(int i) {
        gc2 gc2Var;
        if (i == gc2.LEGACY_RS1.d()) {
            gc2Var = gc2.RS1;
        } else {
            gc2[] values = gc2.values();
            int length = values.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    for (gc2 gc2Var2 : ui0.values()) {
                        if (gc2Var2.d() == i) {
                            gc2Var = gc2Var2;
                        }
                    }
                    throw new a(i);
                }
                gc2 gc2Var3 = values[i2];
                if (gc2Var3.d() == i) {
                    gc2Var = gc2Var3;
                    break;
                }
                i2++;
            }
        }
        return new COSEAlgorithmIdentifier(gc2Var);
    }

    public int b() {
        return this.m.d();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        return (obj instanceof COSEAlgorithmIdentifier) && this.m.d() == ((COSEAlgorithmIdentifier) obj).m.d();
    }

    public int hashCode() {
        return rx1.b(this.m);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.m.d());
    }
}
