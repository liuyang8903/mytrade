package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import defpackage.vm1;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.tools.MQString;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.AccountRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class TerminalNetwork extends TerminalPublisher {
    private long a;

    protected TerminalNetwork(Context context) {
        super(context);
        this.a = 0L;
    }

    private static native String internalNetworkSrvLast();

    private static native String internalNetworkSrvid();

    private native boolean networkAccountStorePassword();

    private native boolean networkGetAccountName(MQString mQString);

    public static int networkGetConnectionType() {
        ConnectivityManager connectivityManager;
        int i;
        try {
            Context context = TerminalNative._sAppContext;
            if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
                return 0;
            }
            if (((TelephonyManager) TerminalNative._sAppContext.getSystemService("phone")) != null) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    if (activeNetworkInfo.getType() == 1) {
                        return 4;
                    }
                    i = activeNetworkInfo.getSubtype();
                }
                return 0;
            }
            i = 0;
            if (i == 20) {
                return 5;
            }
            switch (i) {
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    private native boolean networkInnerConnect(long j, MQString mQString, boolean z, boolean z2);

    private native boolean networkInnerConnect(long j, boolean z, boolean z2);

    private native void networkInnerDisconnect();

    private native boolean networkPointName(MQString mQString);

    private native boolean networkServerName(MQString mQString);

    public static String q() {
        return internalNetworkSrvLast();
    }

    public static String r() {
        return internalNetworkSrvid();
    }

    protected abstract AccountRecord accountsGet(long j);

    public String g() {
        MQString mQString = new MQString();
        String mQString2 = networkPointName(mQString) ? mQString.toString() : null;
        mQString.e();
        return mQString2;
    }

    public long h() {
        return this.a;
    }

    public String i() {
        String str = null;
        if (this.a == 0) {
            return null;
        }
        MQString mQString = new MQString();
        if (networkGetAccountName(mQString) && mQString.length() > 0) {
            str = mQString.toString();
        }
        mQString.e();
        return str;
    }

    protected void j() {
        this.a = 0L;
        FintezaConnect.setBrokerServerName(null);
        FintezaConnect.setBroker(null, null);
    }

    public boolean k(long j) {
        return n(j, false);
    }

    public boolean l(long j, String str, boolean z) {
        return m(j, str, z, false);
    }

    public boolean m(long j, String str, boolean z, boolean z2) {
        boolean networkInnerConnect;
        AccountRecord accountsGet = accountsGet(j);
        if (accountsGet == null) {
            return false;
        }
        if (!accountsGet.s && TextUtils.isEmpty(str)) {
            c(3, 1, (int) accountsGet.n);
            return false;
        }
        this.a = accountsGet.n;
        t(true);
        s(accountsGet.o, j);
        if (str == null || TextUtils.isEmpty(str)) {
            networkInnerConnect = networkInnerConnect(j, z, z2);
        } else {
            if (str.length() > 15) {
                str = str.substring(0, 15);
            }
            MQString mQString = new MQString();
            mQString.a(str);
            networkInnerConnect = networkInnerConnect(j, mQString, z, z2);
            mQString.e();
        }
        if (networkInnerConnect) {
            Settings.m("Registration.FirstRun", false);
            vm1.L(accountsGet.o);
            FintezaConnect.setBrokerServerName(accountsGet.o);
        }
        return networkInnerConnect;
    }

    public boolean n(long j, boolean z) {
        Settings.m("Registration.FirstRun", false);
        return m(j, null, true, z);
    }

    public final native int networkConnectionState();

    public native String networkLinkId();

    public final native void networkSetAvailable(boolean z);

    public void o(boolean z) {
        if (!z) {
            z = !networkAccountStorePassword();
        }
        networkInnerDisconnect();
        t(z);
    }

    public String p() {
        MQString mQString = new MQString();
        String mQString2 = networkServerName(mQString) ? mQString.toString() : null;
        mQString.e();
        return mQString2;
    }

    protected abstract boolean s(String str, long j);

    protected abstract void t(boolean z);
}
