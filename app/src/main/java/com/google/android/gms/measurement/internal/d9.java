package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.content.pm.PackageManager;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import defpackage.g53;
import defpackage.gl3;
import defpackage.gm3;
import defpackage.hl3;
import defpackage.hm3;
import defpackage.kl3;
import defpackage.kw1;
import defpackage.ml3;
import defpackage.mu3;
import defpackage.pc3;
import defpackage.pk3;
import defpackage.q00;
import defpackage.sr3;
import defpackage.tc3;
import defpackage.vv3;
import defpackage.xl3;
import defpackage.yv3;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class d9 implements i5 {
    private static volatile d9 F;
    private final Map A;
    private final Map B;
    private r6 C;
    private String D;
    private final h4 a;
    private final o3 b;
    private k c;
    private q3 d;
    private r8 e;
    private b f;
    private final g9 g;
    private q6 h;
    private a8 i;
    private final u8 j;
    private a4 k;
    private final n4 l;
    private boolean n;
    long o;
    private List p;
    private int q;
    private int r;
    private boolean s;
    private boolean t;
    private boolean u;
    private FileLock v;
    private FileChannel w;
    private List x;
    private List y;
    private long z;
    private boolean m = false;
    private final j9 E = new a9(this);

    d9(f9 f9Var, n4 n4Var) {
        kw1.l(f9Var);
        this.l = n4.H(f9Var.a, null, null);
        this.z = -1L;
        this.j = new u8(this);
        g9 g9Var = new g9(this);
        g9Var.j();
        this.g = g9Var;
        o3 o3Var = new o3(this);
        o3Var.j();
        this.b = o3Var;
        h4 h4Var = new h4(this);
        h4Var.j();
        this.a = h4Var;
        this.A = new HashMap();
        this.B = new HashMap();
        a().z(new v8(this, f9Var));
    }

    static final void G(gl3 gl3Var, int i, String str) {
        List I = gl3Var.I();
        for (int i2 = 0; i2 < I.size(); i2++) {
            if ("_err".equals(((ml3) I.get(i2)).F())) {
                return;
            }
        }
        kl3 D = ml3.D();
        D.C("_err");
        D.B(i);
        ml3 ml3Var = (ml3) D.q();
        kl3 D2 = ml3.D();
        D2.C("_ev");
        D2.D(str);
        ml3 ml3Var2 = (ml3) D2.q();
        gl3Var.y(ml3Var);
        gl3Var.y(ml3Var2);
    }

    static final void H(gl3 gl3Var, String str) {
        List I = gl3Var.I();
        for (int i = 0; i < I.size(); i++) {
            if (str.equals(((ml3) I.get(i)).F())) {
                gl3Var.A(i);
                return;
            }
        }
    }

    private final zzq I(String str) {
        k kVar = this.c;
        R(kVar);
        j5 R = kVar.R(str);
        if (R == null || TextUtils.isEmpty(R.g0())) {
            b().q().b("No app data available; dropping", str);
            return null;
        }
        Boolean J = J(R);
        if (J != null && !J.booleanValue()) {
            b().r().b("App version does not match; dropping. appId", j3.z(str));
            return null;
        }
        String i0 = R.i0();
        String g0 = R.g0();
        long L = R.L();
        String f0 = R.f0();
        long W = R.W();
        long T = R.T();
        boolean J2 = R.J();
        String h0 = R.h0();
        R.A();
        return new zzq(str, i0, g0, L, f0, W, T, (String) null, J2, false, h0, 0L, 0L, 0, R.I(), false, R.b0(), R.a0(), R.U(), R.c(), (String) null, V(str).h(), "", (String) null);
    }

    private final Boolean J(j5 j5Var) {
        try {
            if (j5Var.L() != -2147483648L) {
                if (j5Var.L() == g53.a(this.l.f()).e(j5Var.d0(), 0).versionCode) {
                    return Boolean.TRUE;
                }
            } else {
                String str = g53.a(this.l.f()).e(j5Var.d0(), 0).versionName;
                String g0 = j5Var.g0();
                if (g0 != null && g0.equals(str)) {
                    return Boolean.TRUE;
                }
            }
            return Boolean.FALSE;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private final void K() {
        a().h();
        if (this.s || this.t || this.u) {
            b().v().d("Not stopping services. fetch, network, upload", Boolean.valueOf(this.s), Boolean.valueOf(this.t), Boolean.valueOf(this.u));
            return;
        }
        b().v().a("Stopping uploading service(s)");
        List list = this.p;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        ((List) kw1.l(this.p)).clear();
    }

    private final void L(xl3 xl3Var, long j, boolean z) {
        String str = true != z ? "_lte" : "_se";
        k kVar = this.c;
        R(kVar);
        i9 X = kVar.X(xl3Var.j0(), str);
        i9 i9Var = (X == null || X.e == null) ? new i9(xl3Var.j0(), "auto", str, c().a(), Long.valueOf(j)) : new i9(xl3Var.j0(), "auto", str, c().a(), Long.valueOf(((Long) X.e).longValue() + j));
        gm3 C = hm3.C();
        C.y(str);
        C.z(c().a());
        C.x(((Long) i9Var.e).longValue());
        hm3 hm3Var = (hm3) C.q();
        int w = g9.w(xl3Var, str);
        if (w >= 0) {
            xl3Var.g0(w, hm3Var);
        } else {
            xl3Var.z0(hm3Var);
        }
        if (j > 0) {
            k kVar2 = this.c;
            R(kVar2);
            kVar2.x(i9Var);
            b().v().c("Updated engagement user property. scope, value", true != z ? "lifetime" : "session-scoped", i9Var.e);
        }
    }

    private final void M() {
        long max;
        long j;
        a().h();
        g();
        if (this.o > 0) {
            long abs = 3600000 - Math.abs(c().b() - this.o);
            if (abs > 0) {
                b().v().b("Upload has been suspended. Will update scheduling later in approximately ms", Long.valueOf(abs));
                Z().c();
                r8 r8Var = this.e;
                R(r8Var);
                r8Var.m();
                return;
            }
            this.o = 0L;
        }
        if (!this.l.r() || !O()) {
            b().v().a("Nothing to upload or uploading impossible");
            Z().c();
            r8 r8Var2 = this.e;
            R(r8Var2);
            r8Var2.m();
            return;
        }
        long a = c().a();
        U();
        long max2 = Math.max(0L, ((Long) z2.B.a(null)).longValue());
        k kVar = this.c;
        R(kVar);
        boolean z = true;
        if (!kVar.t()) {
            k kVar2 = this.c;
            R(kVar2);
            if (!kVar2.s()) {
                z = false;
            }
        }
        if (z) {
            String u = U().u();
            if (TextUtils.isEmpty(u) || ".none.".equals(u)) {
                U();
                max = Math.max(0L, ((Long) z2.v.a(null)).longValue());
            } else {
                U();
                max = Math.max(0L, ((Long) z2.w.a(null)).longValue());
            }
        } else {
            U();
            max = Math.max(0L, ((Long) z2.u.a(null)).longValue());
        }
        long a2 = this.i.g.a();
        long a3 = this.i.h.a();
        k kVar3 = this.c;
        R(kVar3);
        long j2 = 0;
        long M = kVar3.M();
        k kVar4 = this.c;
        R(kVar4);
        boolean z2 = z;
        long max3 = Math.max(M, kVar4.N());
        if (max3 == 0) {
            j = 0;
        } else {
            long abs2 = a - Math.abs(max3 - a);
            long abs3 = Math.abs(a2 - a);
            long abs4 = a - Math.abs(a3 - a);
            long max4 = Math.max(a - abs3, abs4);
            long j3 = max2 + abs2;
            if (z2 && max4 > 0) {
                j3 = Math.min(abs2, max4) + max;
            }
            g9 g9Var = this.g;
            R(g9Var);
            j = !g9Var.M(max4, max) ? max4 + max : j3;
            if (abs4 != 0 && abs4 >= abs2) {
                int i = 0;
                while (true) {
                    U();
                    if (i >= Math.min(20, Math.max(0, ((Integer) z2.D.a(null)).intValue()))) {
                        j = 0;
                        break;
                    }
                    U();
                    j += Math.max(j2, ((Long) z2.C.a(null)).longValue()) * (1 << i);
                    if (j > abs4) {
                        break;
                    }
                    i++;
                    j2 = 0;
                }
            }
            j2 = 0;
        }
        if (j == j2) {
            b().v().a("Next upload time is 0");
            Z().c();
            r8 r8Var3 = this.e;
            R(r8Var3);
            r8Var3.m();
            return;
        }
        o3 o3Var = this.b;
        R(o3Var);
        if (!o3Var.m()) {
            b().v().a("No network");
            Z().b();
            r8 r8Var4 = this.e;
            R(r8Var4);
            r8Var4.m();
            return;
        }
        long a4 = this.i.f.a();
        U();
        long max5 = Math.max(0L, ((Long) z2.s.a(null)).longValue());
        g9 g9Var2 = this.g;
        R(g9Var2);
        if (!g9Var2.M(a4, max5)) {
            j = Math.max(j, a4 + max5);
        }
        Z().c();
        long a5 = j - c().a();
        if (a5 <= 0) {
            U();
            a5 = Math.max(0L, ((Long) z2.x.a(null)).longValue());
            this.i.g.b(c().a());
        }
        b().v().b("Upload scheduled in approximately ms", Long.valueOf(a5));
        r8 r8Var5 = this.e;
        R(r8Var5);
        r8Var5.n(a5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:383:0x0b5a, code lost:
    
        if (r9 > (com.google.android.gms.measurement.internal.g.i() + r7)) goto L373;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03af A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0472 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:144:0x04b5 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x0811 A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x085c A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:305:0x087f A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x08f6  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x08fd A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:326:0x092b A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:348:0x08f9  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0b4a A[Catch: all -> 0x00ef, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:389:0x0bd1 A[Catch: all -> 0x00ef, TRY_LEAVE, TryCatch #4 {all -> 0x00ef, blocks: (B:3:0x0014, B:5:0x002b, B:8:0x0033, B:9:0x0046, B:12:0x0056, B:15:0x0081, B:17:0x00b7, B:20:0x00c9, B:22:0x00d3, B:25:0x0523, B:26:0x0100, B:28:0x010e, B:31:0x012e, B:33:0x0134, B:35:0x0146, B:37:0x0154, B:39:0x0164, B:41:0x0171, B:46:0x0176, B:49:0x018f, B:59:0x01e1, B:62:0x01eb, B:64:0x01f9, B:66:0x0244, B:67:0x0218, B:69:0x0228, B:77:0x024f, B:79:0x0282, B:80:0x02ac, B:82:0x02e6, B:83:0x02ec, B:86:0x02f8, B:88:0x032e, B:89:0x0349, B:91:0x034f, B:93:0x035d, B:95:0x0370, B:96:0x0365, B:104:0x0377, B:107:0x037e, B:108:0x0396, B:110:0x03af, B:111:0x03bb, B:114:0x03c5, B:118:0x03e8, B:119:0x03d7, B:128:0x0466, B:130:0x0472, B:133:0x0485, B:135:0x0496, B:137:0x04a2, B:138:0x0511, B:144:0x04b5, B:146:0x04c1, B:149:0x04d6, B:151:0x04e7, B:153:0x04f3, B:157:0x03f0, B:159:0x03fc, B:161:0x0408, B:165:0x044e, B:166:0x0426, B:169:0x0438, B:171:0x043e, B:173:0x0448, B:188:0x053a, B:190:0x0548, B:192:0x0553, B:194:0x0585, B:195:0x055b, B:197:0x0566, B:199:0x056c, B:201:0x0578, B:203:0x0580, B:210:0x0588, B:211:0x0594, B:214:0x059c, B:217:0x05ae, B:218:0x05ba, B:220:0x05c2, B:221:0x05e7, B:223:0x060c, B:225:0x061d, B:227:0x0623, B:229:0x062f, B:230:0x065e, B:232:0x0664, B:236:0x0672, B:234:0x0676, B:238:0x0679, B:239:0x067c, B:240:0x068a, B:242:0x0690, B:244:0x06a0, B:245:0x06a7, B:247:0x06b3, B:249:0x06ba, B:252:0x06bd, B:254:0x06fd, B:255:0x0710, B:257:0x0716, B:260:0x0731, B:262:0x074c, B:264:0x0763, B:266:0x0768, B:268:0x076c, B:270:0x0770, B:272:0x077a, B:273:0x0787, B:275:0x078b, B:277:0x0791, B:278:0x079e, B:279:0x07ac, B:282:0x09e9, B:286:0x07b7, B:354:0x07d2, B:290:0x07f5, B:292:0x0811, B:293:0x0819, B:295:0x081f, B:299:0x0831, B:302:0x0847, B:304:0x085c, B:305:0x087f, B:307:0x088b, B:309:0x08a0, B:310:0x08e1, B:315:0x08fd, B:317:0x0908, B:319:0x090c, B:321:0x0910, B:323:0x0914, B:324:0x0920, B:326:0x092b, B:328:0x0931, B:330:0x094b, B:331:0x0950, B:332:0x09e6, B:334:0x0967, B:336:0x096d, B:339:0x0996, B:341:0x09ba, B:342:0x09c1, B:346:0x09d7, B:347:0x097d, B:358:0x07da, B:360:0x09f4, B:362:0x0a03, B:363:0x0a09, B:364:0x0a11, B:366:0x0a17, B:369:0x0a32, B:371:0x0a43, B:372:0x0ab3, B:374:0x0ab9, B:376:0x0ad1, B:379:0x0ad8, B:380:0x0b07, B:382:0x0b4a, B:384:0x0b7f, B:386:0x0b83, B:387:0x0b8e, B:389:0x0bd1, B:391:0x0bde, B:393:0x0bed, B:396:0x0c06, B:399:0x0c1f, B:400:0x0b5c, B:401:0x0ae0, B:403:0x0aec, B:404:0x0af0, B:405:0x0c36, B:406:0x0c4e, B:409:0x0c56, B:411:0x0c5b, B:414:0x0c6b, B:416:0x0c85, B:417:0x0ca0, B:419:0x0ca9, B:420:0x0cc7, B:426:0x0cb4, B:427:0x0a5b, B:429:0x0a61, B:431:0x0a69, B:432:0x0a70, B:437:0x0a7e, B:438:0x0a85, B:440:0x0aa4, B:441:0x0aab, B:442:0x0aa8, B:443:0x0a82, B:445:0x0a6d, B:447:0x05c7, B:449:0x05cd, B:452:0x0cda), top: B:2:0x0014, inners: #0, #1, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0bed A[Catch: all -> 0x00ef, SQLiteException -> 0x0c05, TRY_LEAVE, TryCatch #1 {SQLiteException -> 0x0c05, blocks: (B:391:0x0bde, B:393:0x0bed), top: B:390:0x0bde, outer: #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final boolean N(java.lang.String r46, long r47) {
        /*
            Method dump skipped, instructions count: 3317
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.N(java.lang.String, long):boolean");
    }

    private final boolean O() {
        a().h();
        g();
        k kVar = this.c;
        R(kVar);
        if (kVar.r()) {
            return true;
        }
        k kVar2 = this.c;
        R(kVar2);
        return !TextUtils.isEmpty(kVar2.Z());
    }

    private final boolean P(gl3 gl3Var, gl3 gl3Var2) {
        kw1.a("_e".equals(gl3Var.H()));
        R(this.g);
        ml3 n = g9.n((hl3) gl3Var.q(), "_sc");
        String G = n == null ? null : n.G();
        R(this.g);
        ml3 n2 = g9.n((hl3) gl3Var2.q(), "_pc");
        String G2 = n2 != null ? n2.G() : null;
        if (G2 == null || !G2.equals(G)) {
            return false;
        }
        kw1.a("_e".equals(gl3Var.H()));
        R(this.g);
        ml3 n3 = g9.n((hl3) gl3Var.q(), "_et");
        if (n3 == null || !n3.U() || n3.C() <= 0) {
            return true;
        }
        long C = n3.C();
        R(this.g);
        ml3 n4 = g9.n((hl3) gl3Var2.q(), "_et");
        if (n4 != null && n4.C() > 0) {
            C += n4.C();
        }
        R(this.g);
        g9.P(gl3Var2, "_et", Long.valueOf(C));
        R(this.g);
        g9.P(gl3Var, "_fr", 1L);
        return true;
    }

    private static final boolean Q(zzq zzqVar) {
        return (TextUtils.isEmpty(zzqVar.n) && TextUtils.isEmpty(zzqVar.C)) ? false : true;
    }

    private static final t8 R(t8 t8Var) {
        if (t8Var == null) {
            throw new IllegalStateException("Upload Component not created");
        }
        if (t8Var.k()) {
            return t8Var;
        }
        throw new IllegalStateException("Component not initialized: ".concat(String.valueOf(t8Var.getClass())));
    }

    public static d9 f0(Context context) {
        kw1.l(context);
        kw1.l(context.getApplicationContext());
        if (F == null) {
            synchronized (d9.class) {
                try {
                    if (F == null) {
                        F = new d9((f9) kw1.l(new f9(context)), null);
                    }
                } finally {
                }
            }
        }
        return F;
    }

    static /* bridge */ /* synthetic */ void k0(d9 d9Var, f9 f9Var) {
        d9Var.a().h();
        d9Var.k = new a4(d9Var);
        k kVar = new k(d9Var);
        kVar.j();
        d9Var.c = kVar;
        d9Var.U().z((f) kw1.l(d9Var.a));
        a8 a8Var = new a8(d9Var);
        a8Var.j();
        d9Var.i = a8Var;
        b bVar = new b(d9Var);
        bVar.j();
        d9Var.f = bVar;
        q6 q6Var = new q6(d9Var);
        q6Var.j();
        d9Var.h = q6Var;
        r8 r8Var = new r8(d9Var);
        r8Var.j();
        d9Var.e = r8Var;
        d9Var.d = new q3(d9Var);
        if (d9Var.q != d9Var.r) {
            d9Var.b().r().c("Not all upload components initialized", Integer.valueOf(d9Var.q), Integer.valueOf(d9Var.r));
        }
        d9Var.m = true;
    }

    final void A(String str, tc3 tc3Var) {
        a().h();
        g();
        this.A.put(str, tc3Var);
        k kVar = this.c;
        R(kVar);
        kw1.l(str);
        kw1.l(tc3Var);
        kVar.h();
        kVar.i();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("consent_state", tc3Var.h());
        try {
            if (kVar.P().insertWithOnConflict("consent_settings", null, contentValues, 5) == -1) {
                kVar.a.b().r().b("Failed to insert/update consent setting (got -1). appId", j3.z(str));
            }
        } catch (SQLiteException e) {
            kVar.a.b().r().c("Error storing consent setting. appId, error", j3.z(str), e);
        }
    }

    final void B(zzlc zzlcVar, zzq zzqVar) {
        long j;
        a().h();
        g();
        if (Q(zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            int n0 = h0().n0(zzlcVar.n);
            if (n0 != 0) {
                k9 h0 = h0();
                String str = zzlcVar.n;
                U();
                String r = h0.r(str, 24, true);
                String str2 = zzlcVar.n;
                h0().B(this.E, zzqVar.m, n0, "_ev", r, str2 != null ? str2.length() : 0);
                return;
            }
            int j0 = h0().j0(zzlcVar.n, zzlcVar.c0());
            if (j0 != 0) {
                k9 h02 = h0();
                String str3 = zzlcVar.n;
                U();
                String r2 = h02.r(str3, 24, true);
                Object c0 = zzlcVar.c0();
                h0().B(this.E, zzqVar.m, j0, "_ev", r2, (c0 == null || !((c0 instanceof String) || (c0 instanceof CharSequence))) ? 0 : c0.toString().length());
                return;
            }
            Object p = h0().p(zzlcVar.n, zzlcVar.c0());
            if (p == null) {
                return;
            }
            if ("_sid".equals(zzlcVar.n)) {
                long j2 = zzlcVar.o;
                String str4 = zzlcVar.r;
                String str5 = (String) kw1.l(zzqVar.m);
                k kVar = this.c;
                R(kVar);
                i9 X = kVar.X(str5, "_sno");
                if (X != null) {
                    Object obj = X.e;
                    if (obj instanceof Long) {
                        j = ((Long) obj).longValue();
                        B(new zzlc("_sno", j2, Long.valueOf(j + 1), str4), zzqVar);
                    }
                }
                if (X != null) {
                    b().w().b("Retrieved last session number from database does not contain a valid (long) value", X.e);
                }
                k kVar2 = this.c;
                R(kVar2);
                q V = kVar2.V(str5, "_s");
                if (V != null) {
                    j = V.c;
                    b().v().b("Backfill the session number. Last used session number", Long.valueOf(j));
                } else {
                    j = 0;
                }
                B(new zzlc("_sno", j2, Long.valueOf(j + 1), str4), zzqVar);
            }
            i9 i9Var = new i9((String) kw1.l(zzqVar.m), (String) kw1.l(zzlcVar.r), zzlcVar.n, zzlcVar.o, p);
            b().v().c("Setting user property", this.l.D().f(i9Var.c), p);
            k kVar3 = this.c;
            R(kVar3);
            kVar3.e0();
            try {
                if ("_id".equals(i9Var.c)) {
                    k kVar4 = this.c;
                    R(kVar4);
                    i9 X2 = kVar4.X(zzqVar.m, "_id");
                    if (X2 != null && !i9Var.e.equals(X2.e)) {
                        k kVar5 = this.c;
                        R(kVar5);
                        kVar5.m(zzqVar.m, "_lair");
                    }
                }
                S(zzqVar);
                k kVar6 = this.c;
                R(kVar6);
                boolean x = kVar6.x(i9Var);
                k kVar7 = this.c;
                R(kVar7);
                kVar7.o();
                if (!x) {
                    b().r().c("Too many unique user properties are set. Ignoring user property", this.l.D().f(i9Var.c), i9Var.e);
                    h0().B(this.E, zzqVar.m, 9, null, null, 0);
                }
                k kVar8 = this.c;
                R(kVar8);
                kVar8.f0();
            } catch (Throwable th) {
                k kVar9 = this.c;
                R(kVar9);
                kVar9.f0();
                throw th;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:265:0x058a, code lost:
    
        if (r13 == null) goto L222;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x012e, code lost:
    
        if (r10 == null) goto L59;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0572: MOVE (r9 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:1395), block:B:275:0x0572 */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02be A[Catch: all -> 0x0034, TRY_ENTER, TryCatch #16 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:10:0x0038, B:12:0x003e, B:14:0x004e, B:16:0x0056, B:18:0x005c, B:20:0x0067, B:22:0x0077, B:24:0x0082, B:26:0x0095, B:28:0x00b4, B:30:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:45:0x010c, B:46:0x0131, B:56:0x0136, B:57:0x0139, B:62:0x013a, B:65:0x0162, B:68:0x016a, B:75:0x019c, B:77:0x02c1, B:79:0x02c7, B:81:0x02d3, B:82:0x02d7, B:84:0x02dd, B:87:0x02f1, B:90:0x02fa, B:92:0x0300, B:96:0x0325, B:97:0x0315, B:100:0x031f, B:106:0x0328, B:108:0x0343, B:111:0x0352, B:113:0x0377, B:115:0x03af, B:117:0x03b4, B:119:0x03bc, B:120:0x03bf, B:122:0x03c4, B:123:0x03c7, B:125:0x03d3, B:127:0x03e9, B:130:0x03ef, B:132:0x03fe, B:133:0x0410, B:135:0x0432, B:137:0x0443, B:139:0x048b, B:141:0x049d, B:142:0x04b2, B:144:0x04bd, B:145:0x04c6, B:147:0x04ab, B:148:0x0509, B:149:0x0478, B:150:0x0482, B:185:0x0291, B:199:0x051f, B:200:0x0522, B:194:0x02be, B:246:0x0523, B:253:0x0560, B:255:0x058d, B:257:0x0593, B:259:0x059e, B:262:0x056e, B:272:0x05a9, B:273:0x05ac), top: B:2:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:199:0x051f A[Catch: all -> 0x0034, TryCatch #16 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:10:0x0038, B:12:0x003e, B:14:0x004e, B:16:0x0056, B:18:0x005c, B:20:0x0067, B:22:0x0077, B:24:0x0082, B:26:0x0095, B:28:0x00b4, B:30:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:45:0x010c, B:46:0x0131, B:56:0x0136, B:57:0x0139, B:62:0x013a, B:65:0x0162, B:68:0x016a, B:75:0x019c, B:77:0x02c1, B:79:0x02c7, B:81:0x02d3, B:82:0x02d7, B:84:0x02dd, B:87:0x02f1, B:90:0x02fa, B:92:0x0300, B:96:0x0325, B:97:0x0315, B:100:0x031f, B:106:0x0328, B:108:0x0343, B:111:0x0352, B:113:0x0377, B:115:0x03af, B:117:0x03b4, B:119:0x03bc, B:120:0x03bf, B:122:0x03c4, B:123:0x03c7, B:125:0x03d3, B:127:0x03e9, B:130:0x03ef, B:132:0x03fe, B:133:0x0410, B:135:0x0432, B:137:0x0443, B:139:0x048b, B:141:0x049d, B:142:0x04b2, B:144:0x04bd, B:145:0x04c6, B:147:0x04ab, B:148:0x0509, B:149:0x0478, B:150:0x0482, B:185:0x0291, B:199:0x051f, B:200:0x0522, B:194:0x02be, B:246:0x0523, B:253:0x0560, B:255:0x058d, B:257:0x0593, B:259:0x059e, B:262:0x056e, B:272:0x05a9, B:273:0x05ac), top: B:2:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0593 A[Catch: all -> 0x0034, TryCatch #16 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:10:0x0038, B:12:0x003e, B:14:0x004e, B:16:0x0056, B:18:0x005c, B:20:0x0067, B:22:0x0077, B:24:0x0082, B:26:0x0095, B:28:0x00b4, B:30:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:45:0x010c, B:46:0x0131, B:56:0x0136, B:57:0x0139, B:62:0x013a, B:65:0x0162, B:68:0x016a, B:75:0x019c, B:77:0x02c1, B:79:0x02c7, B:81:0x02d3, B:82:0x02d7, B:84:0x02dd, B:87:0x02f1, B:90:0x02fa, B:92:0x0300, B:96:0x0325, B:97:0x0315, B:100:0x031f, B:106:0x0328, B:108:0x0343, B:111:0x0352, B:113:0x0377, B:115:0x03af, B:117:0x03b4, B:119:0x03bc, B:120:0x03bf, B:122:0x03c4, B:123:0x03c7, B:125:0x03d3, B:127:0x03e9, B:130:0x03ef, B:132:0x03fe, B:133:0x0410, B:135:0x0432, B:137:0x0443, B:139:0x048b, B:141:0x049d, B:142:0x04b2, B:144:0x04bd, B:145:0x04c6, B:147:0x04ab, B:148:0x0509, B:149:0x0478, B:150:0x0482, B:185:0x0291, B:199:0x051f, B:200:0x0522, B:194:0x02be, B:246:0x0523, B:253:0x0560, B:255:0x058d, B:257:0x0593, B:259:0x059e, B:262:0x056e, B:272:0x05a9, B:273:0x05ac), top: B:2:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0136 A[Catch: all -> 0x0034, TryCatch #16 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:10:0x0038, B:12:0x003e, B:14:0x004e, B:16:0x0056, B:18:0x005c, B:20:0x0067, B:22:0x0077, B:24:0x0082, B:26:0x0095, B:28:0x00b4, B:30:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:45:0x010c, B:46:0x0131, B:56:0x0136, B:57:0x0139, B:62:0x013a, B:65:0x0162, B:68:0x016a, B:75:0x019c, B:77:0x02c1, B:79:0x02c7, B:81:0x02d3, B:82:0x02d7, B:84:0x02dd, B:87:0x02f1, B:90:0x02fa, B:92:0x0300, B:96:0x0325, B:97:0x0315, B:100:0x031f, B:106:0x0328, B:108:0x0343, B:111:0x0352, B:113:0x0377, B:115:0x03af, B:117:0x03b4, B:119:0x03bc, B:120:0x03bf, B:122:0x03c4, B:123:0x03c7, B:125:0x03d3, B:127:0x03e9, B:130:0x03ef, B:132:0x03fe, B:133:0x0410, B:135:0x0432, B:137:0x0443, B:139:0x048b, B:141:0x049d, B:142:0x04b2, B:144:0x04bd, B:145:0x04c6, B:147:0x04ab, B:148:0x0509, B:149:0x0478, B:150:0x0482, B:185:0x0291, B:199:0x051f, B:200:0x0522, B:194:0x02be, B:246:0x0523, B:253:0x0560, B:255:0x058d, B:257:0x0593, B:259:0x059e, B:262:0x056e, B:272:0x05a9, B:273:0x05ac), top: B:2:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02c7 A[Catch: all -> 0x0034, TryCatch #16 {all -> 0x0034, blocks: (B:3:0x0010, B:5:0x0021, B:10:0x0038, B:12:0x003e, B:14:0x004e, B:16:0x0056, B:18:0x005c, B:20:0x0067, B:22:0x0077, B:24:0x0082, B:26:0x0095, B:28:0x00b4, B:30:0x00ba, B:32:0x00bd, B:34:0x00c9, B:35:0x00e0, B:37:0x00f1, B:39:0x00f7, B:45:0x010c, B:46:0x0131, B:56:0x0136, B:57:0x0139, B:62:0x013a, B:65:0x0162, B:68:0x016a, B:75:0x019c, B:77:0x02c1, B:79:0x02c7, B:81:0x02d3, B:82:0x02d7, B:84:0x02dd, B:87:0x02f1, B:90:0x02fa, B:92:0x0300, B:96:0x0325, B:97:0x0315, B:100:0x031f, B:106:0x0328, B:108:0x0343, B:111:0x0352, B:113:0x0377, B:115:0x03af, B:117:0x03b4, B:119:0x03bc, B:120:0x03bf, B:122:0x03c4, B:123:0x03c7, B:125:0x03d3, B:127:0x03e9, B:130:0x03ef, B:132:0x03fe, B:133:0x0410, B:135:0x0432, B:137:0x0443, B:139:0x048b, B:141:0x049d, B:142:0x04b2, B:144:0x04bd, B:145:0x04c6, B:147:0x04ab, B:148:0x0509, B:149:0x0478, B:150:0x0482, B:185:0x0291, B:199:0x051f, B:200:0x0522, B:194:0x02be, B:246:0x0523, B:253:0x0560, B:255:0x058d, B:257:0x0593, B:259:0x059e, B:262:0x056e, B:272:0x05a9, B:273:0x05ac), top: B:2:0x0010, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void C() {
        /*
            Method dump skipped, instructions count: 1459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.C():void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:275|(2:277|(7:279|280|(1:282)|44|(0)(0)|47|(0)(0)))|283|284|285|286|287|288|280|(0)|44|(0)(0)|47|(0)(0)) */
    /* JADX WARN: Can't wrap try/catch for region: R(48:(2:56|(5:58|(1:60)|61|62|63))|64|(2:66|(5:68|(1:70)|71|72|73))(1:246)|74|75|(1:77)|78|(2:80|(1:84))|85|(3:86|87|88)|(13:(3:89|90|91)|(31:136|(4:139|(3:141|142|(3:144|145|(3:147|148|150)(1:230))(1:232))(1:236)|231|137)|237|151|(1:153)|(1:155)|156|(2:160|(2:164|(1:166)))|167|(2:169|(1:171))|172|(3:174|(1:176)|177)|178|(1:182)|183|(1:185)|186|(3:189|190|187)|191|192|193|194|195|(2:196|(2:198|(1:200)(1:215))(3:216|217|(1:222)(1:221)))|202|203|204|(1:206)(2:211|212)|207|208|209)|193|194|195|(3:196|(0)(0)|215)|202|203|204|(0)(0)|207|208|209)|92|(1:94)|95|(2:97|(1:103)(3:100|101|102))(1:239)|104|(1:106)|107|(1:109)|110|(1:112)|113|(1:117)|118|(1:120)|121|(1:123)|124|(1:128)|129|(1:131)|132|238|(0)|156|(3:158|160|(3:162|164|(0)))|167|(0)|172|(0)|178|(2:180|182)|183|(0)|186|(1:187)|191|192) */
    /* JADX WARN: Can't wrap try/catch for region: R(62:(2:56|(5:58|(1:60)|61|62|63))|64|(2:66|(5:68|(1:70)|71|72|73))(1:246)|74|75|(1:77)|78|(2:80|(1:84))|85|86|87|88|(3:89|90|91)|92|(1:94)|95|(2:97|(1:103)(3:100|101|102))(1:239)|104|(1:106)|107|(1:109)|110|(1:112)|113|(1:117)|118|(1:120)|121|(1:123)|124|(1:128)|129|(1:131)|132|(31:136|(4:139|(3:141|142|(3:144|145|(3:147|148|150)(1:230))(1:232))(1:236)|231|137)|237|151|(1:153)|(1:155)|156|(2:160|(2:164|(1:166)))|167|(2:169|(1:171))|172|(3:174|(1:176)|177)|178|(1:182)|183|(1:185)|186|(3:189|190|187)|191|192|193|194|195|(2:196|(2:198|(1:200)(1:215))(3:216|217|(1:222)(1:221)))|202|203|204|(1:206)(2:211|212)|207|208|209)|238|(0)|156|(3:158|160|(3:162|164|(0)))|167|(0)|172|(0)|178|(2:180|182)|183|(0)|186|(1:187)|191|192|193|194|195|(3:196|(0)(0)|215)|202|203|204|(0)(0)|207|208|209) */
    /* JADX WARN: Code restructure failed: missing block: B:201:0x08eb, code lost:
    
        r14 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x099f, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x09a6, code lost:
    
        r2.a.b().r().c("Error storing raw event. appId", com.google.android.gms.measurement.internal.j3.z(r6.a), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x09bc, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x09d7, code lost:
    
        b().r().c("Data loss. Failed to insert raw event metadata. appId", com.google.android.gms.measurement.internal.j3.z(r7.j0()), r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:290:0x026a, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:291:0x026b, code lost:
    
        r14.a.b().r().c("Error pruning currencies. appId", com.google.android.gms.measurement.internal.j3.z(r12), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x05c6 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05d3 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x05e0 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x060b A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x061c A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x065b A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x069f A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x06fe A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x071f A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0744 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:169:0x078c A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:174:0x07a6 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0811 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0832 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0851 A[Catch: all -> 0x0148, TRY_LEAVE, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:198:0x08e1 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0989 A[Catch: all -> 0x0148, SQLiteException -> 0x099f, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x099f, blocks: (B:204:0x097a, B:206:0x0989), top: B:203:0x097a, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x09a1  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x08ed A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0579 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x02e9 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x02a5 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02e6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0342 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x04c7 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0502 A[Catch: all -> 0x0148, TryCatch #3 {all -> 0x0148, blocks: (B:30:0x0122, B:33:0x0132, B:35:0x013c, B:38:0x014b, B:44:0x02d3, B:47:0x0308, B:49:0x0342, B:51:0x0347, B:52:0x035e, B:56:0x0371, B:58:0x038b, B:60:0x0391, B:61:0x03a8, B:66:0x03cf, B:70:0x03f2, B:71:0x0409, B:74:0x041c, B:77:0x0439, B:78:0x044d, B:80:0x0457, B:82:0x0464, B:84:0x046a, B:85:0x0473, B:87:0x0481, B:90:0x0496, B:94:0x04c7, B:95:0x04dc, B:97:0x0502, B:100:0x051a, B:103:0x055b, B:104:0x0589, B:106:0x05c6, B:107:0x05cb, B:109:0x05d3, B:110:0x05d8, B:112:0x05e0, B:113:0x05e5, B:115:0x05f5, B:117:0x05fd, B:118:0x0602, B:120:0x060b, B:121:0x060f, B:123:0x061c, B:124:0x0621, B:126:0x0648, B:128:0x0650, B:129:0x0655, B:131:0x065b, B:132:0x065e, B:134:0x0676, B:136:0x067f, B:137:0x0699, B:139:0x069f, B:142:0x06b3, B:145:0x06bf, B:148:0x06cc, B:234:0x06e5, B:151:0x06f5, B:155:0x06fe, B:156:0x0701, B:158:0x071f, B:160:0x0723, B:162:0x0735, B:164:0x0739, B:166:0x0744, B:167:0x074d, B:169:0x078c, B:171:0x0796, B:172:0x0799, B:174:0x07a6, B:176:0x07c6, B:177:0x07d3, B:178:0x0809, B:180:0x0811, B:182:0x081b, B:183:0x0828, B:185:0x0832, B:186:0x083f, B:187:0x084b, B:189:0x0851, B:192:0x0881, B:194:0x08c4, B:195:0x08cf, B:196:0x08db, B:198:0x08e1, B:202:0x092c, B:204:0x097a, B:206:0x0989, B:207:0x09ec, B:212:0x09a3, B:214:0x09a6, B:217:0x08ed, B:219:0x0917, B:225:0x09bf, B:226:0x09d6, B:229:0x09d7, B:239:0x0579, B:242:0x04ae, B:247:0x02e9, B:248:0x02f0, B:250:0x02f6, B:253:0x0302, B:258:0x015f, B:261:0x016b, B:263:0x0182, B:268:0x01a0, B:271:0x01e0, B:273:0x01e6, B:275:0x01f4, B:277:0x0205, B:279:0x0216, B:280:0x029a, B:282:0x02a5, B:284:0x023d, B:286:0x0257, B:288:0x027f, B:291:0x026b, B:292:0x01ae, B:297:0x01d6), top: B:29:0x0122, inners: #0, #2, #4, #7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void D(com.google.android.gms.measurement.internal.zzaw r33, com.google.android.gms.measurement.internal.zzq r34) {
        /*
            Method dump skipped, instructions count: 2604
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.D(com.google.android.gms.measurement.internal.zzaw, com.google.android.gms.measurement.internal.zzq):void");
    }

    final boolean E() {
        a().h();
        FileLock fileLock = this.v;
        if (fileLock != null && fileLock.isValid()) {
            b().v().a("Storage concurrent access okay");
            return true;
        }
        this.c.a.z();
        try {
            FileChannel channel = new RandomAccessFile(new File(this.l.f().getFilesDir(), "google_app_measurement.db"), "rw").getChannel();
            this.w = channel;
            FileLock tryLock = channel.tryLock();
            this.v = tryLock;
            if (tryLock != null) {
                b().v().a("Storage concurrent access okay");
                return true;
            }
            b().r().a("Storage concurrent data access panic");
            return false;
        } catch (FileNotFoundException e) {
            b().r().b("Failed to acquire storage lock", e);
            return false;
        } catch (IOException e2) {
            b().r().b("Failed to access storage lock file", e2);
            return false;
        } catch (OverlappingFileLockException e3) {
            b().w().b("Storage lock already acquired", e3);
            return false;
        }
    }

    final long F() {
        long a = c().a();
        a8 a8Var = this.i;
        a8Var.i();
        a8Var.h();
        long a2 = a8Var.i.a();
        if (a2 == 0) {
            a2 = a8Var.a.N().u().nextInt(86400000) + 1;
            a8Var.i.b(a2);
        }
        return ((((a + a2) / 1000) / 60) / 60) / 24;
    }

    final j5 S(zzq zzqVar) {
        a().h();
        g();
        kw1.l(zzqVar);
        kw1.f(zzqVar.m);
        vv3.c();
        sr3 sr3Var = null;
        if (U().B(zzqVar.m, z2.v0) && !zzqVar.I.isEmpty()) {
            this.B.put(zzqVar.m, new c9(this, zzqVar.I));
        }
        k kVar = this.c;
        R(kVar);
        j5 R = kVar.R(zzqVar.m);
        tc3 c = V(zzqVar.m).c(tc3.b(zzqVar.H));
        pc3 pc3Var = pc3.AD_STORAGE;
        String o = c.i(pc3Var) ? this.i.o(zzqVar.m, zzqVar.A) : "";
        if (R == null) {
            R = new j5(this.l, zzqVar.m);
            if (c.i(pc3.ANALYTICS_STORAGE)) {
                R.h(i0(c));
            }
            if (c.i(pc3Var)) {
                R.F(o);
            }
        } else if (c.i(pc3Var) && o != null && !o.equals(R.a())) {
            R.F(o);
            if (zzqVar.A && !"00000000-0000-0000-0000-000000000000".equals(this.i.n(zzqVar.m, c).first)) {
                R.h(i0(c));
                k kVar2 = this.c;
                R(kVar2);
                if (kVar2.X(zzqVar.m, "_id") != null) {
                    k kVar3 = this.c;
                    R(kVar3);
                    if (kVar3.X(zzqVar.m, "_lair") == null) {
                        i9 i9Var = new i9(zzqVar.m, "auto", "_lair", c().a(), 1L);
                        k kVar4 = this.c;
                        R(kVar4);
                        kVar4.x(i9Var);
                    }
                }
            }
        } else if (TextUtils.isEmpty(R.e0()) && c.i(pc3.ANALYTICS_STORAGE)) {
            R.h(i0(c));
        }
        R.w(zzqVar.n);
        R.f(zzqVar.C);
        if (!TextUtils.isEmpty(zzqVar.w)) {
            R.v(zzqVar.w);
        }
        long j = zzqVar.q;
        if (j != 0) {
            R.x(j);
        }
        if (!TextUtils.isEmpty(zzqVar.o)) {
            R.j(zzqVar.o);
        }
        R.k(zzqVar.v);
        String str = zzqVar.p;
        if (str != null) {
            R.i(str);
        }
        R.s(zzqVar.r);
        R.D(zzqVar.t);
        if (!TextUtils.isEmpty(zzqVar.s)) {
            R.y(zzqVar.s);
        }
        R.g(zzqVar.A);
        R.E(zzqVar.D);
        R.t(zzqVar.E);
        yv3.c();
        if (U().B(null, z2.t0)) {
            R.H(zzqVar.J);
        }
        mu3.c();
        if (U().B(null, z2.l0)) {
            R.G(zzqVar.F);
        } else {
            mu3.c();
            if (U().B(null, z2.k0)) {
                R.G(null);
            }
        }
        if (R.K()) {
            k kVar5 = this.c;
            R(kVar5);
            kVar5.p(R);
        }
        return R;
    }

    public final b T() {
        b bVar = this.f;
        R(bVar);
        return bVar;
    }

    public final g U() {
        return ((n4) kw1.l(this.l)).z();
    }

    final tc3 V(String str) {
        String str2;
        tc3 tc3Var = tc3.b;
        a().h();
        g();
        tc3 tc3Var2 = (tc3) this.A.get(str);
        if (tc3Var2 != null) {
            return tc3Var2;
        }
        k kVar = this.c;
        R(kVar);
        kw1.l(str);
        kVar.h();
        kVar.i();
        Cursor cursor = null;
        try {
            try {
                cursor = kVar.P().rawQuery("select consent_state from consent_settings where app_id=? limit 1;", new String[]{str});
                if (cursor.moveToFirst()) {
                    str2 = cursor.getString(0);
                    cursor.close();
                } else {
                    cursor.close();
                    str2 = "G1";
                }
                tc3 b = tc3.b(str2);
                A(str, b);
                return b;
            } catch (SQLiteException e) {
                kVar.a.b().r().c("Database error", "select consent_state from consent_settings where app_id=? limit 1;", e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final k W() {
        k kVar = this.c;
        R(kVar);
        return kVar;
    }

    public final e3 X() {
        return this.l.D();
    }

    public final o3 Y() {
        o3 o3Var = this.b;
        R(o3Var);
        return o3Var;
    }

    public final q3 Z() {
        q3 q3Var = this.d;
        if (q3Var != null) {
            return q3Var;
        }
        throw new IllegalStateException("Network broadcast receiver not created");
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final l4 a() {
        return ((n4) kw1.l(this.l)).a();
    }

    public final h4 a0() {
        h4 h4Var = this.a;
        R(h4Var);
        return h4Var;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final j3 b() {
        return ((n4) kw1.l(this.l)).b();
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final q00 c() {
        return ((n4) kw1.l(this.l)).c();
    }

    final n4 c0() {
        return this.l;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final c d() {
        throw null;
    }

    public final q6 d0() {
        q6 q6Var = this.h;
        R(q6Var);
        return q6Var;
    }

    final void e() {
        a().h();
        g();
        if (this.n) {
            return;
        }
        this.n = true;
        if (E()) {
            FileChannel fileChannel = this.w;
            a().h();
            int i = 0;
            if (fileChannel == null || !fileChannel.isOpen()) {
                b().r().a("Bad channel to read from");
            } else {
                ByteBuffer allocate = ByteBuffer.allocate(4);
                try {
                    fileChannel.position(0L);
                    int read = fileChannel.read(allocate);
                    if (read == 4) {
                        allocate.flip();
                        i = allocate.getInt();
                    } else if (read != -1) {
                        b().w().b("Unexpected data length. Bytes read", Integer.valueOf(read));
                    }
                } catch (IOException e) {
                    b().r().b("Failed to read from channel", e);
                }
            }
            int p = this.l.B().p();
            a().h();
            if (i > p) {
                b().r().c("Panic: can't downgrade version. Previous, current version", Integer.valueOf(i), Integer.valueOf(p));
                return;
            }
            if (i < p) {
                FileChannel fileChannel2 = this.w;
                a().h();
                if (fileChannel2 == null || !fileChannel2.isOpen()) {
                    b().r().a("Bad channel to read from");
                } else {
                    ByteBuffer allocate2 = ByteBuffer.allocate(4);
                    allocate2.putInt(p);
                    allocate2.flip();
                    try {
                        fileChannel2.truncate(0L);
                        fileChannel2.write(allocate2);
                        fileChannel2.force(true);
                        if (fileChannel2.size() != 4) {
                            b().r().b("Error writing to channel. Bytes written", Long.valueOf(fileChannel2.size()));
                        }
                        b().v().c("Storage version upgraded. Previous, current version", Integer.valueOf(i), Integer.valueOf(p));
                        return;
                    } catch (IOException e2) {
                        b().r().b("Failed to write to channel", e2);
                    }
                }
                b().r().c("Storage version upgrade failed. Previous, current version", Integer.valueOf(i), Integer.valueOf(p));
            }
        }
    }

    public final a8 e0() {
        return this.i;
    }

    @Override // com.google.android.gms.measurement.internal.i5
    public final Context f() {
        return this.l.f();
    }

    final void g() {
        if (!this.m) {
            throw new IllegalStateException("UploadController is not initialized");
        }
    }

    public final g9 g0() {
        g9 g9Var = this.g;
        R(g9Var);
        return g9Var;
    }

    final void h(String str, xl3 xl3Var) {
        int w;
        int indexOf;
        vv3.c();
        if (U().B(str, z2.o0)) {
            h4 h4Var = this.a;
            R(h4Var);
            Set y = h4Var.y(str);
            if (y != null) {
                xl3Var.v0(y);
            }
        }
        if (U().B(str, z2.q0)) {
            h4 h4Var2 = this.a;
            R(h4Var2);
            if (h4Var2.J(str)) {
                xl3Var.C0();
            }
            h4 h4Var3 = this.a;
            R(h4Var3);
            if (h4Var3.M(str)) {
                if (U().B(str, z2.A0)) {
                    String l0 = xl3Var.l0();
                    if (!TextUtils.isEmpty(l0) && (indexOf = l0.indexOf(".")) != -1) {
                        xl3Var.R(l0.substring(0, indexOf));
                    }
                } else {
                    xl3Var.H0();
                }
            }
        }
        if (U().B(str, z2.r0)) {
            h4 h4Var4 = this.a;
            R(h4Var4);
            if (h4Var4.N(str) && (w = g9.w(xl3Var, "_id")) != -1) {
                xl3Var.u(w);
            }
        }
        if (U().B(str, z2.s0)) {
            h4 h4Var5 = this.a;
            R(h4Var5);
            if (h4Var5.L(str)) {
                xl3Var.D0();
            }
        }
        if (U().B(str, z2.v0)) {
            h4 h4Var6 = this.a;
            R(h4Var6);
            if (h4Var6.I(str)) {
                xl3Var.A0();
                if (U().B(str, z2.w0)) {
                    c9 c9Var = (c9) this.B.get(str);
                    if (c9Var == null || c9Var.b + U().r(str, z2.T) < c().b()) {
                        c9Var = new c9(this);
                        this.B.put(str, c9Var);
                    }
                    xl3Var.K(c9Var.a);
                }
            }
        }
        if (U().B(str, z2.x0)) {
            h4 h4Var7 = this.a;
            R(h4Var7);
            if (h4Var7.K(str)) {
                xl3Var.L0();
            }
        }
    }

    public final k9 h0() {
        return ((n4) kw1.l(this.l)).N();
    }

    final void i(j5 j5Var) {
        defpackage.c8 c8Var;
        defpackage.c8 c8Var2;
        a().h();
        if (TextUtils.isEmpty(j5Var.i0()) && TextUtils.isEmpty(j5Var.b0())) {
            n((String) kw1.l(j5Var.d0()), 204, null, null, null);
            return;
        }
        u8 u8Var = this.j;
        Uri.Builder builder = new Uri.Builder();
        String i0 = j5Var.i0();
        if (TextUtils.isEmpty(i0)) {
            i0 = j5Var.b0();
        }
        defpackage.c8 c8Var3 = null;
        Uri.Builder appendQueryParameter = builder.scheme((String) z2.f.a(null)).encodedAuthority((String) z2.g.a(null)).path("config/app/".concat(String.valueOf(i0))).appendQueryParameter("platform", "android");
        u8Var.a.z().q();
        appendQueryParameter.appendQueryParameter("gmp_version", String.valueOf(73000L)).appendQueryParameter("runtime_version", "0");
        vv3.c();
        if (!u8Var.a.z().B(j5Var.d0(), z2.m0)) {
            builder.appendQueryParameter("app_instance_id", j5Var.e0());
        }
        String uri = builder.build().toString();
        try {
            String str = (String) kw1.l(j5Var.d0());
            URL url = new URL(uri);
            b().v().b("Fetching remote configuration", str);
            h4 h4Var = this.a;
            R(h4Var);
            pk3 t = h4Var.t(str);
            h4 h4Var2 = this.a;
            R(h4Var2);
            String v = h4Var2.v(str);
            if (t != null) {
                if (TextUtils.isEmpty(v)) {
                    c8Var2 = null;
                } else {
                    c8Var2 = new defpackage.c8();
                    c8Var2.put("If-Modified-Since", v);
                }
                vv3.c();
                if (U().B(null, z2.y0)) {
                    h4 h4Var3 = this.a;
                    R(h4Var3);
                    String u = h4Var3.u(str);
                    if (!TextUtils.isEmpty(u)) {
                        if (c8Var2 == null) {
                            c8Var2 = new defpackage.c8();
                        }
                        c8Var3 = c8Var2;
                        c8Var3.put("If-None-Match", u);
                    }
                }
                c8Var = c8Var2;
                this.s = true;
                o3 o3Var = this.b;
                R(o3Var);
                x8 x8Var = new x8(this);
                o3Var.h();
                o3Var.i();
                kw1.l(url);
                kw1.l(x8Var);
                o3Var.a.a().y(new n3(o3Var, str, url, null, c8Var, x8Var));
            }
            c8Var = c8Var3;
            this.s = true;
            o3 o3Var2 = this.b;
            R(o3Var2);
            x8 x8Var2 = new x8(this);
            o3Var2.h();
            o3Var2.i();
            kw1.l(url);
            kw1.l(x8Var2);
            o3Var2.a.a().y(new n3(o3Var2, str, url, null, c8Var, x8Var2));
        } catch (MalformedURLException unused) {
            b().r().c("Failed to parse config URL. Not fetching. appId", j3.z(j5Var.d0()), uri);
        }
    }

    final String i0(tc3 tc3Var) {
        if (!tc3Var.i(pc3.ANALYTICS_STORAGE)) {
            return null;
        }
        byte[] bArr = new byte[16];
        h0().u().nextBytes(bArr);
        return String.format(Locale.US, "%032x", new BigInteger(1, bArr));
    }

    final void j(zzaw zzawVar, zzq zzqVar) {
        zzaw zzawVar2;
        List<zzac> b0;
        List<zzac> b02;
        List<zzac> b03;
        String str;
        kw1.l(zzqVar);
        kw1.f(zzqVar.m);
        a().h();
        g();
        String str2 = zzqVar.m;
        long j = zzawVar.p;
        k3 b = k3.b(zzawVar);
        a().h();
        r6 r6Var = null;
        if (this.C != null && (str = this.D) != null && str.equals(str2)) {
            r6Var = this.C;
        }
        int i = 0;
        k9.y(r6Var, b.d, false);
        zzaw a = b.a();
        R(this.g);
        if (g9.m(a, zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            List list = zzqVar.F;
            if (list == null) {
                zzawVar2 = a;
            } else if (!list.contains(a.m)) {
                b().q().d("Dropping non-safelisted event. appId, event name, origin", str2, a.m, a.o);
                return;
            } else {
                Bundle g0 = a.n.g0();
                g0.putLong("ga_safelisted", 1L);
                zzawVar2 = new zzaw(a.m, new zzau(g0), a.o, a.p);
            }
            k kVar = this.c;
            R(kVar);
            kVar.e0();
            try {
                k kVar2 = this.c;
                R(kVar2);
                kw1.f(str2);
                kVar2.h();
                kVar2.i();
                if (j < 0) {
                    kVar2.a.b().w().c("Invalid time querying timed out conditional properties", j3.z(str2), Long.valueOf(j));
                    b0 = Collections.EMPTY_LIST;
                } else {
                    b0 = kVar2.b0("active=0 and app_id=? and abs(? - creation_timestamp) > trigger_timeout", new String[]{str2, String.valueOf(j)});
                }
                for (zzac zzacVar : b0) {
                    if (zzacVar != null) {
                        b().v().d("User property timed out", zzacVar.m, this.l.D().f(zzacVar.o.n), zzacVar.o.c0());
                        zzaw zzawVar3 = zzacVar.s;
                        if (zzawVar3 != null) {
                            D(new zzaw(zzawVar3, j), zzqVar);
                        }
                        k kVar3 = this.c;
                        R(kVar3);
                        kVar3.J(str2, zzacVar.o.n);
                    }
                }
                k kVar4 = this.c;
                R(kVar4);
                kw1.f(str2);
                kVar4.h();
                kVar4.i();
                if (j < 0) {
                    kVar4.a.b().w().c("Invalid time querying expired conditional properties", j3.z(str2), Long.valueOf(j));
                    b02 = Collections.EMPTY_LIST;
                } else {
                    b02 = kVar4.b0("active<>0 and app_id=? and abs(? - triggered_timestamp) > time_to_live", new String[]{str2, String.valueOf(j)});
                }
                ArrayList arrayList = new ArrayList(b02.size());
                for (zzac zzacVar2 : b02) {
                    if (zzacVar2 != null) {
                        b().v().d("User property expired", zzacVar2.m, this.l.D().f(zzacVar2.o.n), zzacVar2.o.c0());
                        k kVar5 = this.c;
                        R(kVar5);
                        kVar5.m(str2, zzacVar2.o.n);
                        zzaw zzawVar4 = zzacVar2.w;
                        if (zzawVar4 != null) {
                            arrayList.add(zzawVar4);
                        }
                        k kVar6 = this.c;
                        R(kVar6);
                        kVar6.J(str2, zzacVar2.o.n);
                    }
                }
                int size = arrayList.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList.get(i2);
                    i2++;
                    D(new zzaw((zzaw) obj, j), zzqVar);
                }
                k kVar7 = this.c;
                R(kVar7);
                String str3 = zzawVar2.m;
                kw1.f(str2);
                kw1.f(str3);
                kVar7.h();
                kVar7.i();
                if (j < 0) {
                    kVar7.a.b().w().d("Invalid time querying triggered conditional properties", j3.z(str2), kVar7.a.D().d(str3), Long.valueOf(j));
                    b03 = Collections.EMPTY_LIST;
                } else {
                    b03 = kVar7.b0("active=0 and app_id=? and trigger_event_name=? and abs(? - creation_timestamp) <= trigger_timeout", new String[]{str2, str3, String.valueOf(j)});
                }
                ArrayList arrayList2 = new ArrayList(b03.size());
                for (zzac zzacVar3 : b03) {
                    if (zzacVar3 != null) {
                        zzlc zzlcVar = zzacVar3.o;
                        i9 i9Var = new i9((String) kw1.l(zzacVar3.m), zzacVar3.n, zzlcVar.n, j, kw1.l(zzlcVar.c0()));
                        k kVar8 = this.c;
                        R(kVar8);
                        if (kVar8.x(i9Var)) {
                            b().v().d("User property triggered", zzacVar3.m, this.l.D().f(i9Var.c), i9Var.e);
                        } else {
                            b().r().d("Too many active user properties, ignoring", j3.z(zzacVar3.m), this.l.D().f(i9Var.c), i9Var.e);
                        }
                        zzaw zzawVar5 = zzacVar3.u;
                        if (zzawVar5 != null) {
                            arrayList2.add(zzawVar5);
                        }
                        zzacVar3.o = new zzlc(i9Var);
                        zzacVar3.q = true;
                        k kVar9 = this.c;
                        R(kVar9);
                        kVar9.w(zzacVar3);
                    }
                }
                D(zzawVar2, zzqVar);
                int size2 = arrayList2.size();
                while (i < size2) {
                    Object obj2 = arrayList2.get(i);
                    i++;
                    D(new zzaw((zzaw) obj2, j), zzqVar);
                }
                k kVar10 = this.c;
                R(kVar10);
                kVar10.o();
                k kVar11 = this.c;
                R(kVar11);
                kVar11.f0();
            } catch (Throwable th) {
                k kVar12 = this.c;
                R(kVar12);
                kVar12.f0();
                throw th;
            }
        }
    }

    final String j0(zzq zzqVar) {
        try {
            return (String) a().s(new y8(this, zzqVar)).get(30000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            b().r().c("Failed to get app instance id. appId", j3.z(zzqVar.m), e);
            return null;
        }
    }

    final void k(zzaw zzawVar, String str) {
        k kVar = this.c;
        R(kVar);
        j5 R = kVar.R(str);
        if (R == null || TextUtils.isEmpty(R.g0())) {
            b().q().b("No app data available; dropping event", str);
            return;
        }
        Boolean J = J(R);
        if (J == null) {
            if (!"_ui".equals(zzawVar.m)) {
                b().w().b("Could not find package. appId", j3.z(str));
            }
        } else if (!J.booleanValue()) {
            b().r().b("App version does not match; dropping event. appId", j3.z(str));
            return;
        }
        String i0 = R.i0();
        String g0 = R.g0();
        long L = R.L();
        String f0 = R.f0();
        long W = R.W();
        long T = R.T();
        boolean J2 = R.J();
        String h0 = R.h0();
        R.A();
        l(zzawVar, new zzq(str, i0, g0, L, f0, W, T, (String) null, J2, false, h0, 0L, 0L, 0, R.I(), false, R.b0(), R.a0(), R.U(), R.c(), (String) null, V(str).h(), "", (String) null));
    }

    final void l(zzaw zzawVar, zzq zzqVar) {
        kw1.f(zzqVar.m);
        k3 b = k3.b(zzawVar);
        k9 h0 = h0();
        Bundle bundle = b.d;
        k kVar = this.c;
        R(kVar);
        h0.z(bundle, kVar.Q(zzqVar.m));
        h0().A(b, U().n(zzqVar.m));
        zzaw a = b.a();
        if ("_cmp".equals(a.m) && "referrer API v2".equals(a.n.k0("_cis"))) {
            String k0 = a.n.k0("gclid");
            if (!TextUtils.isEmpty(k0)) {
                B(new zzlc("_lgclid", a.p, k0, "auto"), zzqVar);
            }
        }
        j(a, zzqVar);
    }

    final void l0(Runnable runnable) {
        a().h();
        if (this.p == null) {
            this.p = new ArrayList();
        }
        this.p.add(runnable);
    }

    final void m() {
        this.r++;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004f A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x0030, B:13:0x004f, B:14:0x0191, B:25:0x006c, B:29:0x00be, B:30:0x00af, B:33:0x00c6, B:35:0x00d2, B:37:0x00d8, B:38:0x00e0, B:41:0x00f1, B:43:0x00fd, B:45:0x0103, B:49:0x0110, B:52:0x0145, B:54:0x015a, B:55:0x0179, B:57:0x0184, B:59:0x018a, B:60:0x018e, B:61:0x0168, B:62:0x0129, B:64:0x0134), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b A[Catch: all -> 0x0013, TRY_ENTER, TryCatch #1 {all -> 0x0013, blocks: (B:82:0x0010, B:3:0x0016, B:15:0x0199, B:16:0x0120, B:51:0x011b, B:66:0x013f, B:75:0x019f, B:76:0x01a7, B:5:0x0030, B:13:0x004f, B:14:0x0191, B:25:0x006c, B:29:0x00be, B:30:0x00af, B:33:0x00c6, B:35:0x00d2, B:37:0x00d8, B:38:0x00e0, B:41:0x00f1, B:43:0x00fd, B:45:0x0103, B:49:0x0110, B:52:0x0145, B:54:0x015a, B:55:0x0179, B:57:0x0184, B:59:0x018a, B:60:0x018e, B:61:0x0168, B:62:0x0129, B:64:0x0134), top: B:81:0x0010, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x015a A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x0030, B:13:0x004f, B:14:0x0191, B:25:0x006c, B:29:0x00be, B:30:0x00af, B:33:0x00c6, B:35:0x00d2, B:37:0x00d8, B:38:0x00e0, B:41:0x00f1, B:43:0x00fd, B:45:0x0103, B:49:0x0110, B:52:0x0145, B:54:0x015a, B:55:0x0179, B:57:0x0184, B:59:0x018a, B:60:0x018e, B:61:0x0168, B:62:0x0129, B:64:0x0134), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0184 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x0030, B:13:0x004f, B:14:0x0191, B:25:0x006c, B:29:0x00be, B:30:0x00af, B:33:0x00c6, B:35:0x00d2, B:37:0x00d8, B:38:0x00e0, B:41:0x00f1, B:43:0x00fd, B:45:0x0103, B:49:0x0110, B:52:0x0145, B:54:0x015a, B:55:0x0179, B:57:0x0184, B:59:0x018a, B:60:0x018e, B:61:0x0168, B:62:0x0129, B:64:0x0134), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0168 A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x0030, B:13:0x004f, B:14:0x0191, B:25:0x006c, B:29:0x00be, B:30:0x00af, B:33:0x00c6, B:35:0x00d2, B:37:0x00d8, B:38:0x00e0, B:41:0x00f1, B:43:0x00fd, B:45:0x0103, B:49:0x0110, B:52:0x0145, B:54:0x015a, B:55:0x0179, B:57:0x0184, B:59:0x018a, B:60:0x018e, B:61:0x0168, B:62:0x0129, B:64:0x0134), top: B:4:0x0030, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0134 A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #0 {all -> 0x0062, blocks: (B:5:0x0030, B:13:0x004f, B:14:0x0191, B:25:0x006c, B:29:0x00be, B:30:0x00af, B:33:0x00c6, B:35:0x00d2, B:37:0x00d8, B:38:0x00e0, B:41:0x00f1, B:43:0x00fd, B:45:0x0103, B:49:0x0110, B:52:0x0145, B:54:0x015a, B:55:0x0179, B:57:0x0184, B:59:0x018a, B:60:0x018e, B:61:0x0168, B:62:0x0129, B:64:0x0134), top: B:4:0x0030, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void n(java.lang.String r9, int r10, java.lang.Throwable r11, byte[] r12, java.util.Map r13) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.n(java.lang.String, int, java.lang.Throwable, byte[], java.util.Map):void");
    }

    final void o(boolean z) {
        M();
    }

    final void p(int i, Throwable th, byte[] bArr, String str) {
        k kVar;
        long longValue;
        a().h();
        g();
        if (bArr == null) {
            try {
                bArr = new byte[0];
            } catch (Throwable th2) {
                this.t = false;
                K();
                throw th2;
            }
        }
        List<Long> list = (List) kw1.l(this.x);
        this.x = null;
        if (i != 200) {
            if (i == 204) {
                i = 204;
            }
            b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
            this.i.h.b(c().a());
            if (i != 503 || i == 429) {
                this.i.f.b(c().a());
            }
            k kVar2 = this.c;
            R(kVar2);
            kVar2.g0(list);
            M();
            this.t = false;
            K();
        }
        if (th == null) {
            try {
                this.i.g.b(c().a());
                this.i.h.b(0L);
                M();
                b().v().c("Successful upload. Got network response. code, size", Integer.valueOf(i), Integer.valueOf(bArr.length));
                k kVar3 = this.c;
                R(kVar3);
                kVar3.e0();
            } catch (SQLiteException e) {
                b().r().b("Database error while trying to delete uploaded bundles", e);
                this.o = c().b();
                b().v().b("Disable upload, time", Long.valueOf(this.o));
            }
            try {
                for (Long l : list) {
                    try {
                        kVar = this.c;
                        R(kVar);
                        longValue = l.longValue();
                        kVar.h();
                        kVar.i();
                    } catch (SQLiteException e2) {
                        List list2 = this.y;
                        if (list2 == null || !list2.contains(l)) {
                            throw e2;
                        }
                    }
                    try {
                        if (kVar.P().delete("queue", "rowid=?", new String[]{String.valueOf(longValue)}) != 1) {
                            throw new SQLiteException("Deleted fewer rows from queue than expected");
                        }
                    } catch (SQLiteException e3) {
                        kVar.a.b().r().b("Failed to delete a bundle in a queue table", e3);
                        throw e3;
                    }
                }
                k kVar4 = this.c;
                R(kVar4);
                kVar4.o();
                k kVar5 = this.c;
                R(kVar5);
                kVar5.f0();
                this.y = null;
                o3 o3Var = this.b;
                R(o3Var);
                if (o3Var.m() && O()) {
                    C();
                } else {
                    this.z = -1L;
                    M();
                }
                this.o = 0L;
                this.t = false;
                K();
            } catch (Throwable th3) {
                k kVar6 = this.c;
                R(kVar6);
                kVar6.f0();
                throw th3;
            }
        }
        b().v().c("Network upload failed. Will retry later. code, error", Integer.valueOf(i), th);
        this.i.h.b(c().a());
        if (i != 503) {
        }
        this.i.f.b(c().a());
        k kVar22 = this.c;
        R(kVar22);
        kVar22.g0(list);
        M();
        this.t = false;
        K();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:(2:94|95)|(2:97|(9:99|(3:101|(2:103|(1:105))(1:126)|125)(1:127)|106|(1:108)(1:124)|109|110|111|112|(4:114|(1:116)(1:120)|117|(1:119))))|128|111|112|(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x04bf, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x04c0, code lost:
    
        b().r().c("Application info is null, first open report might be inaccurate. appId", com.google.android.gms.measurement.internal.j3.z(r8), r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:114:0x04d3 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0294, B:74:0x02be, B:76:0x02c8, B:78:0x02d7, B:79:0x03c6, B:81:0x03f2, B:82:0x03f5, B:84:0x041e, B:88:0x04f2, B:89:0x04f5, B:90:0x056a, B:95:0x0433, B:97:0x0458, B:99:0x0460, B:101:0x0466, B:105:0x0479, B:106:0x048e, B:109:0x049a, B:112:0x04af, B:114:0x04d3, B:116:0x04db, B:117:0x04e3, B:119:0x04e9, B:123:0x04c0, B:126:0x0485, B:131:0x0444, B:132:0x02ea, B:134:0x0317, B:135:0x0328, B:137:0x032f, B:139:0x0335, B:141:0x033f, B:143:0x0345, B:145:0x034b, B:147:0x0351, B:149:0x0356, B:154:0x037e, B:158:0x0383, B:159:0x0397, B:160:0x03a7, B:162:0x03b7, B:163:0x0507, B:165:0x0537, B:166:0x053a, B:167:0x054e, B:169:0x0552, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x054e A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0294, B:74:0x02be, B:76:0x02c8, B:78:0x02d7, B:79:0x03c6, B:81:0x03f2, B:82:0x03f5, B:84:0x041e, B:88:0x04f2, B:89:0x04f5, B:90:0x056a, B:95:0x0433, B:97:0x0458, B:99:0x0460, B:101:0x0466, B:105:0x0479, B:106:0x048e, B:109:0x049a, B:112:0x04af, B:114:0x04d3, B:116:0x04db, B:117:0x04e3, B:119:0x04e9, B:123:0x04c0, B:126:0x0485, B:131:0x0444, B:132:0x02ea, B:134:0x0317, B:135:0x0328, B:137:0x032f, B:139:0x0335, B:141:0x033f, B:143:0x0345, B:145:0x034b, B:147:0x0351, B:149:0x0356, B:154:0x037e, B:158:0x0383, B:159:0x0397, B:160:0x03a7, B:162:0x03b7, B:163:0x0507, B:165:0x0537, B:166:0x053a, B:167:0x054e, B:169:0x0552, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0270 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0294, B:74:0x02be, B:76:0x02c8, B:78:0x02d7, B:79:0x03c6, B:81:0x03f2, B:82:0x03f5, B:84:0x041e, B:88:0x04f2, B:89:0x04f5, B:90:0x056a, B:95:0x0433, B:97:0x0458, B:99:0x0460, B:101:0x0466, B:105:0x0479, B:106:0x048e, B:109:0x049a, B:112:0x04af, B:114:0x04d3, B:116:0x04db, B:117:0x04e3, B:119:0x04e9, B:123:0x04c0, B:126:0x0485, B:131:0x0444, B:132:0x02ea, B:134:0x0317, B:135:0x0328, B:137:0x032f, B:139:0x0335, B:141:0x033f, B:143:0x0345, B:145:0x034b, B:147:0x0351, B:149:0x0356, B:154:0x037e, B:158:0x0383, B:159:0x0397, B:160:0x03a7, B:162:0x03b7, B:163:0x0507, B:165:0x0537, B:166:0x053a, B:167:0x054e, B:169:0x0552, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011e A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0294, B:74:0x02be, B:76:0x02c8, B:78:0x02d7, B:79:0x03c6, B:81:0x03f2, B:82:0x03f5, B:84:0x041e, B:88:0x04f2, B:89:0x04f5, B:90:0x056a, B:95:0x0433, B:97:0x0458, B:99:0x0460, B:101:0x0466, B:105:0x0479, B:106:0x048e, B:109:0x049a, B:112:0x04af, B:114:0x04d3, B:116:0x04db, B:117:0x04e3, B:119:0x04e9, B:123:0x04c0, B:126:0x0485, B:131:0x0444, B:132:0x02ea, B:134:0x0317, B:135:0x0328, B:137:0x032f, B:139:0x0335, B:141:0x033f, B:143:0x0345, B:145:0x034b, B:147:0x0351, B:149:0x0356, B:154:0x037e, B:158:0x0383, B:159:0x0397, B:160:0x03a7, B:162:0x03b7, B:163:0x0507, B:165:0x0537, B:166:0x053a, B:167:0x054e, B:169:0x0552, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0203 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0294, B:74:0x02be, B:76:0x02c8, B:78:0x02d7, B:79:0x03c6, B:81:0x03f2, B:82:0x03f5, B:84:0x041e, B:88:0x04f2, B:89:0x04f5, B:90:0x056a, B:95:0x0433, B:97:0x0458, B:99:0x0460, B:101:0x0466, B:105:0x0479, B:106:0x048e, B:109:0x049a, B:112:0x04af, B:114:0x04d3, B:116:0x04db, B:117:0x04e3, B:119:0x04e9, B:123:0x04c0, B:126:0x0485, B:131:0x0444, B:132:0x02ea, B:134:0x0317, B:135:0x0328, B:137:0x032f, B:139:0x0335, B:141:0x033f, B:143:0x0345, B:145:0x034b, B:147:0x0351, B:149:0x0356, B:154:0x037e, B:158:0x0383, B:159:0x0397, B:160:0x03a7, B:162:0x03b7, B:163:0x0507, B:165:0x0537, B:166:0x053a, B:167:0x054e, B:169:0x0552, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x023d A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0294, B:74:0x02be, B:76:0x02c8, B:78:0x02d7, B:79:0x03c6, B:81:0x03f2, B:82:0x03f5, B:84:0x041e, B:88:0x04f2, B:89:0x04f5, B:90:0x056a, B:95:0x0433, B:97:0x0458, B:99:0x0460, B:101:0x0466, B:105:0x0479, B:106:0x048e, B:109:0x049a, B:112:0x04af, B:114:0x04d3, B:116:0x04db, B:117:0x04e3, B:119:0x04e9, B:123:0x04c0, B:126:0x0485, B:131:0x0444, B:132:0x02ea, B:134:0x0317, B:135:0x0328, B:137:0x032f, B:139:0x0335, B:141:0x033f, B:143:0x0345, B:145:0x034b, B:147:0x0351, B:149:0x0356, B:154:0x037e, B:158:0x0383, B:159:0x0397, B:160:0x03a7, B:162:0x03b7, B:163:0x0507, B:165:0x0537, B:166:0x053a, B:167:0x054e, B:169:0x0552, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0261 A[Catch: all -> 0x00c2, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0294, B:74:0x02be, B:76:0x02c8, B:78:0x02d7, B:79:0x03c6, B:81:0x03f2, B:82:0x03f5, B:84:0x041e, B:88:0x04f2, B:89:0x04f5, B:90:0x056a, B:95:0x0433, B:97:0x0458, B:99:0x0460, B:101:0x0466, B:105:0x0479, B:106:0x048e, B:109:0x049a, B:112:0x04af, B:114:0x04d3, B:116:0x04db, B:117:0x04e3, B:119:0x04e9, B:123:0x04c0, B:126:0x0485, B:131:0x0444, B:132:0x02ea, B:134:0x0317, B:135:0x0328, B:137:0x032f, B:139:0x0335, B:141:0x033f, B:143:0x0345, B:145:0x034b, B:147:0x0351, B:149:0x0356, B:154:0x037e, B:158:0x0383, B:159:0x0397, B:160:0x03a7, B:162:0x03b7, B:163:0x0507, B:165:0x0537, B:166:0x053a, B:167:0x054e, B:169:0x0552, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #2, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0280 A[Catch: all -> 0x00c2, TRY_LEAVE, TryCatch #0 {all -> 0x00c2, blocks: (B:24:0x00a5, B:26:0x00b4, B:30:0x010b, B:32:0x011e, B:34:0x0136, B:36:0x015d, B:39:0x01b5, B:41:0x01c0, B:43:0x01cf, B:47:0x0203, B:49:0x020e, B:52:0x0221, B:55:0x022f, B:58:0x023a, B:60:0x023d, B:64:0x025c, B:66:0x0261, B:68:0x0280, B:72:0x0294, B:74:0x02be, B:76:0x02c8, B:78:0x02d7, B:79:0x03c6, B:81:0x03f2, B:82:0x03f5, B:84:0x041e, B:88:0x04f2, B:89:0x04f5, B:90:0x056a, B:95:0x0433, B:97:0x0458, B:99:0x0460, B:101:0x0466, B:105:0x0479, B:106:0x048e, B:109:0x049a, B:112:0x04af, B:114:0x04d3, B:116:0x04db, B:117:0x04e3, B:119:0x04e9, B:123:0x04c0, B:126:0x0485, B:131:0x0444, B:132:0x02ea, B:134:0x0317, B:135:0x0328, B:137:0x032f, B:139:0x0335, B:141:0x033f, B:143:0x0345, B:145:0x034b, B:147:0x0351, B:149:0x0356, B:154:0x037e, B:158:0x0383, B:159:0x0397, B:160:0x03a7, B:162:0x03b7, B:163:0x0507, B:165:0x0537, B:166:0x053a, B:167:0x054e, B:169:0x0552, B:170:0x0270, B:174:0x01e7, B:180:0x00c5, B:182:0x00c9, B:185:0x00da, B:187:0x00eb, B:189:0x00f5, B:193:0x00fd), top: B:23:0x00a5, inners: #2, #4, #5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void q(com.google.android.gms.measurement.internal.zzq r26) {
        /*
            Method dump skipped, instructions count: 1413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.measurement.internal.d9.q(com.google.android.gms.measurement.internal.zzq):void");
    }

    final void r() {
        this.q++;
    }

    final void s(zzac zzacVar) {
        zzq I = I((String) kw1.l(zzacVar.m));
        if (I != null) {
            t(zzacVar, I);
        }
    }

    final void t(zzac zzacVar, zzq zzqVar) {
        kw1.l(zzacVar);
        kw1.f(zzacVar.m);
        kw1.l(zzacVar.o);
        kw1.f(zzacVar.o.n);
        a().h();
        g();
        if (Q(zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            k kVar = this.c;
            R(kVar);
            kVar.e0();
            try {
                S(zzqVar);
                String str = (String) kw1.l(zzacVar.m);
                k kVar2 = this.c;
                R(kVar2);
                zzac S = kVar2.S(str, zzacVar.o.n);
                if (S != null) {
                    b().q().c("Removing conditional user property", zzacVar.m, this.l.D().f(zzacVar.o.n));
                    k kVar3 = this.c;
                    R(kVar3);
                    kVar3.J(str, zzacVar.o.n);
                    if (S.q) {
                        k kVar4 = this.c;
                        R(kVar4);
                        kVar4.m(str, zzacVar.o.n);
                    }
                    zzaw zzawVar = zzacVar.w;
                    if (zzawVar != null) {
                        zzau zzauVar = zzawVar.n;
                        D((zzaw) kw1.l(h0().w0(str, ((zzaw) kw1.l(zzacVar.w)).m, zzauVar != null ? zzauVar.g0() : null, S.n, zzacVar.w.p, true, true)), zzqVar);
                    }
                } else {
                    b().w().c("Conditional user property doesn't exist", j3.z(zzacVar.m), this.l.D().f(zzacVar.o.n));
                }
                k kVar5 = this.c;
                R(kVar5);
                kVar5.o();
                k kVar6 = this.c;
                R(kVar6);
                kVar6.f0();
            } catch (Throwable th) {
                k kVar7 = this.c;
                R(kVar7);
                kVar7.f0();
                throw th;
            }
        }
    }

    final void u(zzlc zzlcVar, zzq zzqVar) {
        a().h();
        g();
        if (Q(zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            if ("_npa".equals(zzlcVar.n) && zzqVar.D != null) {
                b().q().a("Falling back to manifest metadata value for ad personalization");
                B(new zzlc("_npa", c().a(), Long.valueOf(true != zzqVar.D.booleanValue() ? 0L : 1L), "auto"), zzqVar);
                return;
            }
            b().q().b("Removing user property", this.l.D().f(zzlcVar.n));
            k kVar = this.c;
            R(kVar);
            kVar.e0();
            try {
                S(zzqVar);
                if ("_id".equals(zzlcVar.n)) {
                    k kVar2 = this.c;
                    R(kVar2);
                    kVar2.m((String) kw1.l(zzqVar.m), "_lair");
                }
                k kVar3 = this.c;
                R(kVar3);
                kVar3.m((String) kw1.l(zzqVar.m), zzlcVar.n);
                k kVar4 = this.c;
                R(kVar4);
                kVar4.o();
                b().q().b("User property removed", this.l.D().f(zzlcVar.n));
                k kVar5 = this.c;
                R(kVar5);
                kVar5.f0();
            } catch (Throwable th) {
                k kVar6 = this.c;
                R(kVar6);
                kVar6.f0();
                throw th;
            }
        }
    }

    final void v(zzq zzqVar) {
        if (this.x != null) {
            ArrayList arrayList = new ArrayList();
            this.y = arrayList;
            arrayList.addAll(this.x);
        }
        k kVar = this.c;
        R(kVar);
        String str = (String) kw1.l(zzqVar.m);
        kw1.f(str);
        kVar.h();
        kVar.i();
        try {
            SQLiteDatabase P = kVar.P();
            String[] strArr = {str};
            int delete = P.delete("apps", "app_id=?", strArr) + P.delete("events", "app_id=?", strArr) + P.delete("user_attributes", "app_id=?", strArr) + P.delete("conditional_properties", "app_id=?", strArr) + P.delete("raw_events", "app_id=?", strArr) + P.delete("raw_events_metadata", "app_id=?", strArr) + P.delete("queue", "app_id=?", strArr) + P.delete("audience_filter_values", "app_id=?", strArr) + P.delete("main_event_params", "app_id=?", strArr) + P.delete("default_event_params", "app_id=?", strArr);
            if (delete > 0) {
                kVar.a.b().v().c("Reset analytics data. app, records", str, Integer.valueOf(delete));
            }
        } catch (SQLiteException e) {
            kVar.a.b().r().c("Error resetting analytics data. appId, error", j3.z(str), e);
        }
        if (zzqVar.t) {
            q(zzqVar);
        }
    }

    public final void w(String str, r6 r6Var) {
        a().h();
        String str2 = this.D;
        if (str2 == null || str2.equals(str) || r6Var != null) {
            this.D = str;
            this.C = r6Var;
        }
    }

    protected final void x() {
        a().h();
        k kVar = this.c;
        R(kVar);
        kVar.h0();
        if (this.i.g.a() == 0) {
            this.i.g.b(c().a());
        }
        M();
    }

    final void y(zzac zzacVar) {
        zzq I = I((String) kw1.l(zzacVar.m));
        if (I != null) {
            z(zzacVar, I);
        }
    }

    final void z(zzac zzacVar, zzq zzqVar) {
        kw1.l(zzacVar);
        kw1.f(zzacVar.m);
        kw1.l(zzacVar.n);
        kw1.l(zzacVar.o);
        kw1.f(zzacVar.o.n);
        a().h();
        g();
        if (Q(zzqVar)) {
            if (!zzqVar.t) {
                S(zzqVar);
                return;
            }
            zzac zzacVar2 = new zzac(zzacVar);
            boolean z = false;
            zzacVar2.q = false;
            k kVar = this.c;
            R(kVar);
            kVar.e0();
            try {
                k kVar2 = this.c;
                R(kVar2);
                zzac S = kVar2.S((String) kw1.l(zzacVar2.m), zzacVar2.o.n);
                if (S != null && !S.n.equals(zzacVar2.n)) {
                    b().w().d("Updating a conditional user property with different origin. name, origin, origin (from DB)", this.l.D().f(zzacVar2.o.n), zzacVar2.n, S.n);
                }
                if (S != null && S.q) {
                    zzacVar2.n = S.n;
                    zzacVar2.p = S.p;
                    zzacVar2.t = S.t;
                    zzacVar2.r = S.r;
                    zzacVar2.u = S.u;
                    zzacVar2.q = true;
                    zzlc zzlcVar = zzacVar2.o;
                    zzacVar2.o = new zzlc(zzlcVar.n, S.o.o, zzlcVar.c0(), S.o.r);
                } else if (TextUtils.isEmpty(zzacVar2.r)) {
                    zzlc zzlcVar2 = zzacVar2.o;
                    zzacVar2.o = new zzlc(zzlcVar2.n, zzacVar2.p, zzlcVar2.c0(), zzacVar2.o.r);
                    zzacVar2.q = true;
                    z = true;
                }
                if (zzacVar2.q) {
                    zzlc zzlcVar3 = zzacVar2.o;
                    i9 i9Var = new i9((String) kw1.l(zzacVar2.m), zzacVar2.n, zzlcVar3.n, zzlcVar3.o, kw1.l(zzlcVar3.c0()));
                    k kVar3 = this.c;
                    R(kVar3);
                    if (kVar3.x(i9Var)) {
                        b().q().d("User property updated immediately", zzacVar2.m, this.l.D().f(i9Var.c), i9Var.e);
                    } else {
                        b().r().d("(2)Too many active user properties, ignoring", j3.z(zzacVar2.m), this.l.D().f(i9Var.c), i9Var.e);
                    }
                    if (z && zzacVar2.u != null) {
                        D(new zzaw(zzacVar2.u, zzacVar2.p), zzqVar);
                    }
                }
                k kVar4 = this.c;
                R(kVar4);
                if (kVar4.w(zzacVar2)) {
                    b().q().d("Conditional property added", zzacVar2.m, this.l.D().f(zzacVar2.o.n), zzacVar2.o.c0());
                } else {
                    b().r().d("Too many conditional properties, ignoring", j3.z(zzacVar2.m), this.l.D().f(zzacVar2.o.n), zzacVar2.o.c0());
                }
                k kVar5 = this.c;
                R(kVar5);
                kVar5.o();
                k kVar6 = this.c;
                R(kVar6);
                kVar6.f0();
            } catch (Throwable th) {
                k kVar7 = this.c;
                R(kVar7);
                kVar7.f0();
                throw th;
            }
        }
    }
}
