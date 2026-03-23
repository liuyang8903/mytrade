package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.kw1;
import defpackage.tp3;
import defpackage.z72;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@Deprecated
/* loaded from: classes.dex */
public class RegisteredKey extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RegisteredKey> CREATOR = new tp3();
    private final KeyHandle m;
    private final String n;
    String o;

    public RegisteredKey(KeyHandle keyHandle, String str, String str2) {
        this.m = (KeyHandle) kw1.l(keyHandle);
        this.o = str;
        this.n = str2;
    }

    public String c0() {
        return this.n;
    }

    public String d0() {
        return this.o;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisteredKey)) {
            return false;
        }
        RegisteredKey registeredKey = (RegisteredKey) obj;
        String str = this.o;
        if (str == null) {
            if (registeredKey.o != null) {
                return false;
            }
        } else if (!str.equals(registeredKey.o)) {
            return false;
        }
        if (!this.m.equals(registeredKey.m)) {
            return false;
        }
        String str2 = this.n;
        if (str2 == null) {
            if (registeredKey.n != null) {
                return false;
            }
        } else if (!str2.equals(registeredKey.n)) {
            return false;
        }
        return true;
    }

    public KeyHandle g0() {
        return this.m;
    }

    public int hashCode() {
        String str = this.o;
        int hashCode = (((str == null ? 0 : str.hashCode()) + 31) * 31) + this.m.hashCode();
        String str2 = this.n;
        return (hashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyHandle", Base64.encodeToString(this.m.c0(), 11));
            if (this.m.d0() != ProtocolVersion.UNKNOWN) {
                jSONObject.put("version", this.m.d0().toString());
            }
            if (this.m.g0() != null) {
                jSONObject.put("transports", this.m.g0().toString());
            }
            String str = this.o;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            String str2 = this.n;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return jSONObject.toString();
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int a = z72.a(parcel);
        z72.r(parcel, 2, g0(), i, false);
        z72.t(parcel, 3, d0(), false);
        z72.t(parcel, 4, c0(), false);
        z72.b(parcel, a);
    }
}
