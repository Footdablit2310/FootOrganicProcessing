package com.footdablit2310.footorganicprocessing.registry;

import com.footdablit2310.footorganicprocessing.FootOrganicProcessing;
import com.footdablit2310.footlib.easy_register.FootEasyRegisterSystem;
import com.footdablit2310.footlib.easy_register.builders.FERFluidBuilder;

import net.neoforged.neoforge.fluids.BaseFlowingFluid;

public final class ModFluids {

    private static final FootEasyRegisterSystem FER = FootOrganicProcessing.FER;

    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> SYNGAS =
            FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("syngas")
                    .createFromProperties(ModFluidProperties.SYNGAS_PROPS)
                    .bucketItem()
                    .setFluidBlock()
                    .register();

    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> BIO_OIL =
            FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("bio_oil")
                    .createFromProperties(ModFluidProperties.BIO_OIL_PROPS)
                    .bucketItem()
                    .setFluidBlock()
                    .register();

    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> AROMATICS =
            FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("aromatics")
                    .createFromProperties(ModFluidProperties.AROMATICS_PROPS)
                    .bucketItem()
                    .setFluidBlock()
                    .register();

    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> LIGHT_HC =
            FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("light_hydrocarbons")
                    .createFromProperties(ModFluidProperties.LIGHT_HC_PROPS)
                    .bucketItem()
                    .setFluidBlock()
                    .register();

    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> HYDROCARBONS =
            FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("hydrocarbons")
                    .createFromProperties(ModFluidProperties.HYDROCARBONS_PROPS)
                    .bucketItem()
                    .setFluidBlock()
                    .register();

    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> CRACKED_GAS =
            FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("cracked_gas")
                    .createFromProperties(ModFluidProperties.CRACKED_GAS_PROPS)
                    .bucketItem()
                    .setFluidBlock()
                    .register();

    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> TAR =
            FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("tar")
                    .createFromProperties(ModFluidProperties.TAR_PROPS)
                    .bucketItem()
                    .setFluidBlock()
                    .register();

    public static final FERFluidBuilder.FluidRegistration<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing> METHANOL =
            FER.<BaseFlowingFluid.Source, BaseFlowingFluid.Flowing>fluid("methanol")
                    .createFromProperties(ModFluidProperties.METHANOL_PROPS)
                    .bucketItem()
                    .setFluidBlock()
                    .register();

    private ModFluids() {}
}