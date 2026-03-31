package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import android.os.Build;
import android.os.StrictMode;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import defpackage.c92;
import defpackage.j73;
import defpackage.l40;
import defpackage.pb;
import defpackage.pf;
import defpackage.r40;
import defpackage.rb1;
import defpackage.sa1;
import defpackage.x40;
import defpackage.z72;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@SuppressLint({"ThreadPoolCreation"})
/* loaded from: classes.dex */
public class ExecutorsRegistrar implements ComponentRegistrar {
    static final sa1 a = new sa1(new z72() { // from class: an0
        @Override // defpackage.z72
        public final Object get() {
            ScheduledExecutorService m;
            m = ExecutorsRegistrar.m(Executors.newFixedThreadPool(4, ExecutorsRegistrar.k("Firebase Background", 10, ExecutorsRegistrar.i())));
            return m;
        }
    });
    static final sa1 b = new sa1(new z72() { // from class: bn0
        @Override // defpackage.z72
        public final Object get() {
            ScheduledExecutorService m;
            m = ExecutorsRegistrar.m(Executors.newFixedThreadPool(Math.max(2, Runtime.getRuntime().availableProcessors()), ExecutorsRegistrar.k("Firebase Lite", 0, ExecutorsRegistrar.l())));
            return m;
        }
    });
    static final sa1 c = new sa1(new z72() { // from class: cn0
        @Override // defpackage.z72
        public final Object get() {
            ScheduledExecutorService m;
            m = ExecutorsRegistrar.m(Executors.newCachedThreadPool(ExecutorsRegistrar.j("Firebase Blocking", 11)));
            return m;
        }
    });
    static final sa1 d = new sa1(new z72() { // from class: dn0
        @Override // defpackage.z72
        public final Object get() {
            ScheduledExecutorService newSingleThreadScheduledExecutor;
            newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(ExecutorsRegistrar.j("Firebase Scheduler", 0));
            return newSingleThreadScheduledExecutor;
        }
    });

    public static /* synthetic */ ScheduledExecutorService a(r40 r40Var) {
        return (ScheduledExecutorService) b.get();
    }

    public static /* synthetic */ ScheduledExecutorService e(r40 r40Var) {
        return (ScheduledExecutorService) c.get();
    }

    public static /* synthetic */ ScheduledExecutorService g(r40 r40Var) {
        return (ScheduledExecutorService) a.get();
    }

    private static StrictMode.ThreadPolicy i() {
        StrictMode.ThreadPolicy.Builder detectNetwork = new StrictMode.ThreadPolicy.Builder().detectNetwork();
        int i = Build.VERSION.SDK_INT;
        detectNetwork.detectResourceMismatches();
        if (i >= 26) {
            detectNetwork.detectUnbufferedIo();
        }
        return detectNetwork.penaltyLog().build();
    }

    private static ThreadFactory j(String str, int i) {
        return new b(str, i, null);
    }

    private static ThreadFactory k(String str, int i, StrictMode.ThreadPolicy threadPolicy) {
        return new b(str, i, threadPolicy);
    }

    private static StrictMode.ThreadPolicy l() {
        return new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog().build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ScheduledExecutorService m(ExecutorService executorService) {
        return new o(executorService, (ScheduledExecutorService) d.get());
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        return Arrays.asList(l40.d(c92.a(pb.class, ScheduledExecutorService.class), c92.a(pb.class, ExecutorService.class), c92.a(pb.class, Executor.class)).f(new x40() { // from class: en0
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return ExecutorsRegistrar.g(r40Var);
            }
        }).d(), l40.d(c92.a(pf.class, ScheduledExecutorService.class), c92.a(pf.class, ExecutorService.class), c92.a(pf.class, Executor.class)).f(new x40() { // from class: fn0
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return ExecutorsRegistrar.e(r40Var);
            }
        }).d(), l40.d(c92.a(rb1.class, ScheduledExecutorService.class), c92.a(rb1.class, ExecutorService.class), c92.a(rb1.class, Executor.class)).f(new x40() { // from class: gn0
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                return ExecutorsRegistrar.a(r40Var);
            }
        }).d(), l40.c(c92.a(j73.class, Executor.class)).f(new x40() { // from class: hn0
            @Override // defpackage.x40
            public final Object a(r40 r40Var) {
                Executor executor;
                executor = h73.INSTANCE;
                return executor;
            }
        }).d());
    }
}
