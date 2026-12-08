TravelAgent的后端代码，使用的是dashscope调用的是阿里百炼平台的qwen-plus，使用Mysql来进行持久化操作，调用高德地图api获得地理信息和地图，后续优化应该要在LocationServiceImpl里面再写四个方法分别对应步行路径规划 API URL，公交路径规划 API URL，驾车路径规划 API URL，骑行路径规划 API URL，用每个方法分别拼出各自的uri得到高德返回的数据然后在TravelTools里写四个方法，通过用户的要求进行工具Tools的选择，使ai输出更加准确
<img width="853" height="509" alt="屏幕截图 2026-12-08 233821" src="https://github.com/user-attachments/assets/d4c36a22-a505-41c0-bca3-57dd855730d1" />
<img width="853" height="510" alt="屏幕截图 2026-12-08 233702" src="https://github.com/user-attachments/assets/2a15d383-12ec-4f38-8a1d-0bb40bab4bc3" />
<img width="853" height="508" alt="屏幕截图 2026-12-08 233616" src="https://github.com/user-attachments/assets/5326d5af-748a-419d-b172-bb22a44659ee" />
