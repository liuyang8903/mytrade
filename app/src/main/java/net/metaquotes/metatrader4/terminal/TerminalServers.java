package net.metaquotes.metatrader4.terminal;

import android.content.Context;
import defpackage.eu2;
import defpackage.fb1;
import defpackage.oy0;
import defpackage.qh;
import defpackage.y52;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import net.metaquotes.metatrader4.network.BrokerInfo;
import net.metaquotes.metatrader4.types.ServerLabelInfo;
import net.metaquotes.metatrader4.types.ServerRecord;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class TerminalServers extends TerminalNetwork {
    protected TerminalServers(Context context) {
        super(context);
    }

    private native boolean addServer(Context context, String str, String str2, String str3, String str4, int i, int i2, boolean z, String[] strArr, int[] iArr, String[] strArr2);

    public static native ServerRecord get(byte[] bArr);

    private native int serversBaseInitialize(String str, List<String> list);

    private native void serversBaseShutdown();

    private native boolean updateServer(String str, String str2, String str3, String str4, int i, int i2, boolean z, String[] strArr, int[] iArr, String[] strArr2);

    public static String w(String str) {
        return str.replace('+', ' ').replace('_', ' ');
    }

    public static List x(List list) {
        if (list == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            linkedList.add(w((String) it.next()));
        }
        return linkedList;
    }

    public static Set y() {
        HashSet hashSet = new HashSet();
        List d = y52.d();
        if (d != null && !d.isEmpty()) {
            hashSet.addAll(d);
        }
        ArrayList arrayList = new ArrayList();
        a r0 = a.r0();
        if (r0 != null && r0.serversGet(arrayList)) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ServerRecord serverRecord = (ServerRecord) obj;
                if (serverRecord != null && serverRecord.q > 0) {
                    hashSet.add(serverRecord.m);
                }
            }
        }
        return hashSet;
    }

    public final boolean A(String str, List list, boolean z) {
        if (str == null) {
            return serversFilter("", "", list, z);
        }
        return serversFilter(w(str), str.replace("-", "").replace("_", " ").replaceAll("[^\\w ]", "").replaceAll("[ ]{2,}", " "), list, z);
    }

    public void B(Context context) {
        serversBaseShutdown();
    }

    public boolean C(String str, String str2, String str3, qh qhVar) {
        return updateServer(str, str2, str3, qhVar.f(), qhVar.c(), qhVar.b(), qhVar.h(), (String[]) qhVar.a().toArray(new String[0]), new fb1().a(qhVar.e()), new oy0().a(qhVar.d()));
    }

    public final native ServerRecord filteredAt(int i);

    public final native int filteredCount();

    public native byte[] getServerHash(String str);

    public final native boolean serversFilter(String str, String str2, List<ServerRecord> list, boolean z);

    public final native ServerRecord serversFind(String str);

    public final native ServerRecord serversGet(String str);

    public final native boolean serversGet(List<ServerRecord> list);

    public final native ServerLabelInfo serversGetLabelInfo(byte[] bArr);

    public final native void serversPreferential(List<String> list);

    public final native ServerRecord seversGetForAccount(long j);

    public boolean u(BrokerInfo brokerInfo) {
        qh qhVar;
        if (brokerInfo == null || brokerInfo.getServers() == null || brokerInfo.getServers().isEmpty() || (qhVar = brokerInfo.getServers().get(0)) == null) {
            return false;
        }
        return v(brokerInfo.getCompany(), brokerInfo.website, brokerInfo.logoHash, qhVar);
    }

    public boolean v(String str, String str2, String str3, qh qhVar) {
        return addServer(TerminalNative._sAppContext, str, str2, str3, qhVar.f(), qhVar.c(), qhVar.b(), qhVar.h(), (String[]) qhVar.a().toArray(new String[0]), new fb1().a(qhVar.e()), new oy0().a(qhVar.d()));
    }

    public boolean z(Context context) {
        StringBuilder o = eu2.o(context);
        if (o == null) {
            return false;
        }
        o.append("servers.dat");
        return serversBaseInitialize(o.toString(), y52.d()) != -1;
    }
}
