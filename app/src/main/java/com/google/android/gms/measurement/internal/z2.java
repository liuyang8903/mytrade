package com.google.android.gms.measurement.internal;

import android.content.Context;
import defpackage.au3;
import defpackage.av3;
import defpackage.du3;
import defpackage.dv3;
import defpackage.ew3;
import defpackage.gu3;
import defpackage.gv3;
import defpackage.hw3;
import defpackage.ju3;
import defpackage.jv3;
import defpackage.kw3;
import defpackage.mu3;
import defpackage.mv3;
import defpackage.nw3;
import defpackage.on3;
import defpackage.pu3;
import defpackage.pv3;
import defpackage.su3;
import defpackage.sv3;
import defpackage.vv3;
import defpackage.yn3;
import defpackage.yv3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class z2 {
    public static final y2 A0;
    public static final y2 B0;
    public static final y2 C0;
    public static final y2 D0;
    public static final y2 L;
    public static final y2 M;
    public static final y2 N;
    public static final y2 O;
    public static final y2 P;
    public static final y2 Q;
    public static final y2 R;
    public static final y2 S;
    public static final y2 T;
    public static final y2 U;
    public static final y2 V;
    public static final y2 W;
    public static final y2 X;
    public static final y2 Y;
    public static final y2 Z;
    public static final y2 a0;
    public static final y2 b0;
    public static final y2 c0;
    public static final y2 d0;
    public static final y2 e0;
    public static final y2 f0;
    public static final y2 g0;
    public static final y2 h0;
    public static final y2 i0;
    public static final y2 j0;
    public static final y2 k0;
    public static final y2 l0;
    public static final y2 m0;
    public static final y2 n0;
    public static final y2 o0;
    public static final y2 p0;
    public static final y2 q0;
    public static final y2 r0;
    public static final y2 s0;
    public static final y2 t0;
    public static final y2 u0;
    public static final y2 v0;
    public static final y2 w0;
    public static final y2 x0;
    public static final y2 y0;
    public static final y2 z0;
    private static final List a = Collections.synchronizedList(new ArrayList());
    private static final Set b = Collections.synchronizedSet(new HashSet());
    public static final y2 c = a("measurement.ad_id_cache_time", 10000L, 10000L, new v2() { // from class: com.google.android.gms.measurement.internal.f0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.n());
        }
    });
    public static final y2 d = a("measurement.monitoring.sample_period_millis", 86400000L, 86400000L, new v2() { // from class: com.google.android.gms.measurement.internal.x
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.x());
        }
    });
    public static final y2 e = a("measurement.config.cache_time", 86400000L, 3600000L, new v2() { // from class: com.google.android.gms.measurement.internal.j0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.p());
        }
    });
    public static final y2 f = a("measurement.config.url_scheme", "https", "https", new v2() { // from class: com.google.android.gms.measurement.internal.v0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return gu3.l();
        }
    });
    public static final y2 g = a("measurement.config.url_authority", "app-measurement.com", "app-measurement.com", new v2() { // from class: com.google.android.gms.measurement.internal.i1
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return gu3.k();
        }
    });
    public static final y2 h = a("measurement.upload.max_bundles", 100, 100, new v2() { // from class: com.google.android.gms.measurement.internal.u1
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.I());
        }
    });
    public static final y2 i = a("measurement.upload.max_batch_size", 65536, 65536, new v2() { // from class: com.google.android.gms.measurement.internal.h2
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.f());
        }
    });
    public static final y2 j = a("measurement.upload.max_bundle_size", 65536, 65536, new v2() { // from class: com.google.android.gms.measurement.internal.p2
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.H());
        }
    });
    public static final y2 k = a("measurement.upload.max_events_per_bundle", 1000, 1000, new v2() { // from class: com.google.android.gms.measurement.internal.q2
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.L());
        }
    });
    public static final y2 l = a("measurement.upload.max_events_per_day", 100000, 100000, new v2() { // from class: com.google.android.gms.measurement.internal.r2
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.b());
        }
    });
    public static final y2 m = a("measurement.upload.max_error_events_per_day", 1000, 1000, new v2() { // from class: com.google.android.gms.measurement.internal.q0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.K());
        }
    });
    public static final y2 n = a("measurement.upload.max_public_events_per_day", 50000, 50000, new v2() { // from class: com.google.android.gms.measurement.internal.c1
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.c());
        }
    });
    public static final y2 o = a("measurement.upload.max_conversions_per_day", 10000, 10000, new v2() { // from class: com.google.android.gms.measurement.internal.n1
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.J());
        }
    });
    public static final y2 p = a("measurement.upload.max_realtime_events_per_day", 10, 10, new v2() { // from class: com.google.android.gms.measurement.internal.z1
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.e());
        }
    });
    public static final y2 q = a("measurement.store.max_stored_events_per_app", 100000, 100000, new v2() { // from class: com.google.android.gms.measurement.internal.k2
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.s());
        }
    });
    public static final y2 r = a("measurement.upload.url", "https://app-measurement.com/a", "https://app-measurement.com/a", new v2() { // from class: com.google.android.gms.measurement.internal.s2
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return gu3.m();
        }
    });
    public static final y2 s = a("measurement.upload.backoff_period", 43200000L, 43200000L, new v2() { // from class: com.google.android.gms.measurement.internal.t2
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.E());
        }
    });
    public static final y2 t = a("measurement.upload.window_interval", 3600000L, 3600000L, new v2() { // from class: com.google.android.gms.measurement.internal.u2
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.i());
        }
    });
    public static final y2 u = a("measurement.upload.interval", 3600000L, 3600000L, new v2() { // from class: com.google.android.gms.measurement.internal.u
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.G());
        }
    });
    public static final y2 v = a("measurement.upload.realtime_upload_interval", 10000L, 10000L, new v2() { // from class: com.google.android.gms.measurement.internal.w
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.y());
        }
    });
    public static final y2 w = a("measurement.upload.debug_upload_interval", 1000L, 1000L, new v2() { // from class: com.google.android.gms.measurement.internal.y
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.q());
        }
    });
    public static final y2 x = a("measurement.upload.minimum_delay", 500L, 500L, new v2() { // from class: com.google.android.gms.measurement.internal.z
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.w());
        }
    });
    public static final y2 y = a("measurement.alarm_manager.minimum_interval", 60000L, 60000L, new v2() { // from class: com.google.android.gms.measurement.internal.a0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.v());
        }
    });
    public static final y2 z = a("measurement.upload.stale_data_deletion_interval", 86400000L, 86400000L, new v2() { // from class: com.google.android.gms.measurement.internal.b0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.B());
        }
    });
    public static final y2 A = a("measurement.upload.refresh_blacklisted_config_interval", 604800000L, 604800000L, new v2() { // from class: com.google.android.gms.measurement.internal.c0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.z());
        }
    });
    public static final y2 B = a("measurement.upload.initial_upload_delay_time", 15000L, 15000L, new v2() { // from class: com.google.android.gms.measurement.internal.d0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.F());
        }
    });
    public static final y2 C = a("measurement.upload.retry_time", 1800000L, 1800000L, new v2() { // from class: com.google.android.gms.measurement.internal.e0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.h());
        }
    });
    public static final y2 D = a("measurement.upload.retry_count", 6, 6, new v2() { // from class: com.google.android.gms.measurement.internal.g0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.g());
        }
    });
    public static final y2 E = a("measurement.upload.max_queue_time", 2419200000L, 2419200000L, new v2() { // from class: com.google.android.gms.measurement.internal.h0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.d());
        }
    });
    public static final y2 F = a("measurement.lifetimevalue.max_currency_tracked", 4, 4, new v2() { // from class: com.google.android.gms.measurement.internal.i0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.r());
        }
    });
    public static final y2 G = a("measurement.audience.filter_result_max_count", 200, 200, new v2() { // from class: com.google.android.gms.measurement.internal.k0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Integer.valueOf((int) gu3.u());
        }
    });
    public static final y2 H = a("measurement.upload.max_public_user_properties", 25, 25, null);
    public static final y2 I = a("measurement.upload.max_event_name_cardinality", 500, 500, null);
    public static final y2 J = a("measurement.upload.max_public_event_params", 25, 25, null);
    public static final y2 K = a("measurement.service_client.idle_disconnect_millis", 5000L, 5000L, new v2() { // from class: com.google.android.gms.measurement.internal.l0
        @Override // com.google.android.gms.measurement.internal.v2
        public final Object a() {
            y2 y2Var = z2.c;
            return Long.valueOf(gu3.A());
        }
    });

    static {
        Boolean bool = Boolean.FALSE;
        L = a("measurement.test.boolean_flag", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.m0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(pv3.g());
            }
        });
        M = a("measurement.test.string_flag", "---", "---", new v2() { // from class: com.google.android.gms.measurement.internal.n0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return pv3.f();
            }
        });
        N = a("measurement.test.long_flag", -1L, -1L, new v2() { // from class: com.google.android.gms.measurement.internal.o0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Long.valueOf(pv3.d());
            }
        });
        O = a("measurement.test.int_flag", -2, -2, new v2() { // from class: com.google.android.gms.measurement.internal.p0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Integer.valueOf((int) pv3.c());
            }
        });
        Double valueOf = Double.valueOf(-3.0d);
        P = a("measurement.test.double_flag", valueOf, valueOf, new v2() { // from class: com.google.android.gms.measurement.internal.r0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Double.valueOf(pv3.b());
            }
        });
        Q = a("measurement.experiment.max_ids", 50, 50, new v2() { // from class: com.google.android.gms.measurement.internal.s0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Integer.valueOf((int) gu3.t());
            }
        });
        R = a("measurement.max_bundles_per_iteration", 100, 100, new v2() { // from class: com.google.android.gms.measurement.internal.t0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Integer.valueOf((int) gu3.o());
            }
        });
        S = a("measurement.sdk.attribution.cache.ttl", 604800000L, 604800000L, new v2() { // from class: com.google.android.gms.measurement.internal.u0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Long.valueOf(gu3.C());
            }
        });
        T = a("measurement.redaction.app_instance_id.ttl", 7200000L, 7200000L, new v2() { // from class: com.google.android.gms.measurement.internal.x0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Long.valueOf(gu3.D());
            }
        });
        Boolean bool2 = Boolean.TRUE;
        U = a("measurement.collection.log_event_and_bundle_v2", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.y0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(sv3.c());
            }
        });
        V = a("measurement.quality.checksum", bool, bool, null);
        W = a("measurement.audience.use_bundle_end_timestamp_for_non_sequence_property_filters", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.z0
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(su3.e());
            }
        });
        X = a("measurement.audience.refresh_event_count_filters_timestamp", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.a1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(su3.d());
            }
        });
        Y = a("measurement.audience.use_bundle_timestamp_for_event_count_filters", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.b1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(su3.f());
            }
        });
        Z = a("measurement.sdk.collection.retrieve_deeplink_from_bow_2", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.d1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(kw3.c());
            }
        });
        a0 = a("measurement.sdk.collection.last_deep_link_referrer_campaign2", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.e1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(jv3.c());
            }
        });
        b0 = a("measurement.lifecycle.app_in_background_parameter", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.f1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(mv3.c());
            }
        });
        c0 = a("measurement.integration.disable_firebase_instance_id", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.g1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(hw3.d());
            }
        });
        d0 = a("measurement.collection.service.update_with_analytics_fix", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.h1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(nw3.c());
            }
        });
        e0 = a("measurement.client.firebase_feature_rollout.v1.enable", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.j1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(pu3.d());
            }
        });
        f0 = a("measurement.client.sessions.check_on_reset_and_enable2", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.k1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(dv3.d());
            }
        });
        g0 = a("measurement.collection.synthetic_data_mitigation", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.l1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(ew3.c());
            }
        });
        h0 = a("measurement.service.storage_consent_support_version", 203600, 203600, new v2() { // from class: com.google.android.gms.measurement.internal.m1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Integer.valueOf((int) ju3.b());
            }
        });
        i0 = a("measurement.client.click_identifier_control.dev", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.o1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(au3.c());
            }
        });
        j0 = a("measurement.service.click_identifier_control", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.p1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(du3.c());
            }
        });
        k0 = a("measurement.service.store_null_safelist", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.q1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(mu3.d());
            }
        });
        l0 = a("measurement.service.store_safelist", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.r1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(mu3.e());
            }
        });
        m0 = a("measurement.redaction.no_aiid_in_config_request", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.s1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.l());
            }
        });
        n0 = a("measurement.redaction.config_redacted_fields", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.t1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.f());
            }
        });
        o0 = a("measurement.redaction.upload_redacted_fields", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.v1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.o());
            }
        });
        p0 = a("measurement.redaction.upload_subdomain_override", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.w1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.p());
            }
        });
        q0 = a("measurement.redaction.device_info", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.y1
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.g());
            }
        });
        r0 = a("measurement.redaction.user_id", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.a2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.q());
            }
        });
        s0 = a("measurement.redaction.google_signals", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.b2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.k());
            }
        });
        t0 = a("measurement.collection.enable_session_stitching_token.service", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.c2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(yv3.e());
            }
        });
        u0 = a("measurement.collection.enable_session_stitching_token.client.dev", bool, bool, new v2() { // from class: com.google.android.gms.measurement.internal.d2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(yv3.d());
            }
        });
        v0 = a("measurement.redaction.app_instance_id", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.e2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.d());
            }
        });
        w0 = a("measurement.redaction.populate_ephemeral_app_instance_id", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.f2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.j());
            }
        });
        x0 = a("measurement.redaction.enhanced_uid", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.g2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.i());
            }
        });
        y0 = a("measurement.redaction.e_tag", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.i2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.h());
            }
        });
        z0 = a("measurement.redaction.client_ephemeral_aiid_generation", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.j2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.e());
            }
        });
        A0 = a("measurement.redaction.retain_major_os_version", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.l2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.m());
            }
        });
        B0 = a("measurement.redaction.scion_payload_generator", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.m2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(vv3.n());
            }
        });
        C0 = a("measurement.audience.dynamic_filters.oob_fix", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.n2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(av3.d());
            }
        });
        D0 = a("measurement.service.clear_global_params_on_uninstall", bool2, bool2, new v2() { // from class: com.google.android.gms.measurement.internal.o2
            @Override // com.google.android.gms.measurement.internal.v2
            public final Object a() {
                y2 y2Var = z2.c;
                return Boolean.valueOf(gv3.d());
            }
        });
    }

    static y2 a(String str, Object obj, Object obj2, v2 v2Var) {
        y2 y2Var = new y2(str, obj, obj2, v2Var, null);
        a.add(y2Var);
        return y2Var;
    }

    public static Map c(Context context) {
        on3 b2 = on3.b(context.getContentResolver(), yn3.a("com.google.android.gms.measurement"), new Runnable() { // from class: je3
            @Override // java.lang.Runnable
            public final void run() {
                qo3.d();
            }
        });
        return b2 == null ? Collections.EMPTY_MAP : b2.c();
    }
}
