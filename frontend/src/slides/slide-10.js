window.slideDataMap.set(10, `
  <div class="w-[1440px] h-[810px] slide-bg flex flex-col relative overflow-hidden">
    <!-- Header -->
    <div class="h-[100px] flex items-center px-16 border-b-2 border-primary">
      <h1 class="text-[40px] font-bold font-title text-primary">市场规模持续扩张</h1>
    </div>
    
    <!-- Content -->
    <div class="flex-1 px-16 py-6 flex gap-6">
      <!-- Left: Overall Market -->
      <div class="w-1/2 flex flex-col gap-4">
        <h3 class="text-xl font-semibold font-title text-neutral">整体市场预测</h3>
        
        <div class="bg-white rounded-lg shadow-md p-5 flex-1 flex flex-col justify-center">
          <div class="text-center mb-4">
            <p class="text-base font-body text-neutral mb-2">2028年市场规模</p>
            <p class="text-[56px] font-bold font-title text-primary leading-none">持续增长</p>
          </div>
          
          <div class="flex items-center justify-center gap-4 mb-4">
            <div class="flex-1 bg-gray-100 rounded-full h-3">
              <div class="bg-gradient-to-r from-primary to-accent-1 h-3 rounded-full flex items-center justify-center text-white font-bold text-sm" style="width: 85%">
                8-10%
              </div>
            </div>
            <p class="text-sm font-body text-neutral">年复合增长率</p>
          </div>
        </div>
        
        <div class="bg-gradient-to-br from-accent-1 to-accent-2 rounded-lg shadow-md p-4 text-white">
          <h4 class="text-lg font-semibold font-title mb-3">增长驱动因素</h4>
          <div class="grid grid-cols-2 gap-2">
            <div class="flex items-center gap-2">
              <span class="text-xl">📈</span>
              <span class="text-sm font-body">消费升级</span>
            </div>
            <div class="flex items-center gap-2">
              <span class="text-xl">🌙</span>
              <span class="text-sm font-body">夜间经济</span>
            </div>
            <div class="flex items-center gap-2">
              <span class="text-xl">🤝</span>
              <span class="text-sm font-body">社交需求</span>
            </div>
            <div class="flex items-center gap-2">
              <span class="text-xl">💻</span>
              <span class="text-sm font-body">技术创新</span>
            </div>
          </div>
        </div>
      </div>
      
      <!-- Right: Submarket & Data -->
      <div class="w-1/2 flex flex-col gap-4">
        <h3 class="text-xl font-semibold font-title text-neutral">餐酒吧细分市场</h3>
        
        <div class="bg-white rounded-lg shadow-md p-5">
          <div class="flex justify-between items-center mb-4">
            <span class="text-base font-body text-neutral">2024年市场规模</span>
            <span class="text-4xl font-bold font-title text-accent-2">301亿</span>
          </div>
          
          <div class="flex items-center justify-between mb-3">
            <span class="text-base font-body text-neutral">2025-2029复合增长率</span>
            <span class="text-3xl font-bold font-title text-accent-1">15.4%</span>
          </div>
          
          <div class="bg-accent-2 rounded-lg p-3 text-white text-center">
            <p class="text-base font-body">增长最快的细分赛道</p>
          </div>
        </div>
        
        <!-- Support Data -->
        <div class="bg-gradient-to-r from-primary to-accent-1 rounded-lg shadow-md p-5 text-white">
          <h4 class="text-lg font-semibold font-title mb-3">2025年最新数据</h4>
          <div class="space-y-3">
            <div class="flex items-center justify-between">
              <div class="flex items-center gap-2">
                <div class="w-2 h-2 bg-white rounded-full"></div>
                <span class="text-sm font-body">夜间消费规模</span>
              </div>
              <span class="font-bold text-xl">+55%</span>
            </div>
            <div class="flex items-center justify-between">
              <div class="flex items-center gap-2">
                <div class="w-2 h-2 bg-white rounded-full"></div>
                <span class="text-sm font-body">交易订单</span>
              </div>
              <span class="font-bold text-xl">+49%</span>
            </div>
          </div>
        </div>
        
        <div class="bg-white rounded-lg shadow-md p-4 border-l-4 border-primary">
          <p class="text-sm font-body text-neutral">
            <span class="font-bold text-primary">核心洞察:</span> 细分赛道增速远超整体市场,餐酒吧成为新增长点
          </p>
        </div>
      </div>
    </div>
    
    <!-- Bottom Decorative Bar -->
    <div class="absolute bottom-0 left-0 w-full h-2 bg-gradient-to-r from-primary via-accent-1 to-accent-2"></div>
  </div>
`);
